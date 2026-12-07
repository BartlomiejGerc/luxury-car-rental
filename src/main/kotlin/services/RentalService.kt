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
}