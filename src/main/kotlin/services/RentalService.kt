package services

import models.Rental

class RentalService(
    private val carService: CarService,
    private val customerService: CustomerService
) {

    private var rentals = ArrayList<Rental>()
    private var lastId = 0

    private fun getId(): Int {
        return lastId++
    }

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
}