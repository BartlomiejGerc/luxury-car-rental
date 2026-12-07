package services

import models.Rental
import persistence.Serializer
import persistence.XMLSerializer
import java.io.File

/**
 * Manages rental bookings between cars and customers.
 * Handles rental costs, booking history and revenue reports.
 *
 * @property carService Provides access to available cars.
 * @property customerService Provides access to customers.
 * @property serializer Handles rental data persistence.
 */
class RentalService(
    private val carService: CarService,
    private val customerService: CustomerService,
    private val serializer: Serializer = XMLSerializer(File("rentals.xml"))
) {

    private var rentals = ArrayList<Rental>()
    private var lastId = 0

    private fun getId(): Int {
        return lastId++
    }
    /**
     * Creates a rental booking for an existing car and customer.
     *
     * @param carId The ID of the selected car.
     * @param customerId The ID of the customer.
     * @param rentalDays The number of rental days.
     * @return True if the rental was successfully created.
     */
    fun addRental(carId: Int, customerId: Int, rentalDays: Int): Boolean {
        val car = carService.findCar(carId)
        val customer = customerService.findCustomer(customerId)

        if (car == null || customer == null || rentalDays <= 0) {
            return false
        }

        val totalCost = car.dailyRate * rentalDays

        val rental = Rental(
            getId(),
            carId,
            customerId,
            rentalDays,
            totalCost
        )

        return rentals.add(rental)
    }

    fun listAllRentals(): List<Rental> {
        return rentals
    }

    fun findRental(id: Int): Rental? {
        return rentals.find { it.id == id }
    }

    fun deleteRental(id: Int): Boolean {
        return rentals.removeIf { it.id == id }
    }

    fun updateRental(id: Int, rentalDays: Int): Boolean {
        val rental = findRental(id) ?: return false
        val car = carService.findCar(rental.carId) ?: return false

        if (rentalDays <= 0) {
            return false
        }

        rental.rentalDays = rentalDays
        rental.totalCost = car.dailyRate * rentalDays

        return true
    }

    fun hasCarRentals(carId: Int): Boolean {
        return rentals.any { it.carId == carId }
    }

    fun hasCustomerRentals(customerId: Int): Boolean {
        return rentals.any { it.customerId == customerId }
    }

    fun customerRentalHistory(customerId: Int): List<Rental> {
        return rentals.filter { it.customerId == customerId }
    }
    /**
     * Calculates the total value of all recorded rental bookings.
     *
     * @return The total booked rental revenue.
     */
    fun totalRentalRevenue(): Double {
        return rentals.sumOf { it.totalCost }
    }

    fun mostPopularCar(): String {
        val mostRented = rentals.groupingBy { it.carId }
            .eachCount()
            .maxByOrNull { it.value }

        if (mostRented == null) {
            return "No rentals available"
        }

        val car = carService.findCar(mostRented.key)

        return if (car != null) {
            "${car.brand} ${car.model}"
        } else {
            "Car not found"
        }
    }

    fun store() {
        serializer.write(rentals)
    }

    fun load() {
        val array = serializer.read(Array<Rental>::class.java)
        rentals = array.toCollection(ArrayList())
        lastId = (rentals.maxOfOrNull { it.id } ?: -1) + 1
    }

   }