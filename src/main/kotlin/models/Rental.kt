package models

data class Rental(
    var id: Int,
    var carId: Int = 0,
    var customerId: Int = 0,
    var rentalDays: Int = 0,
    var totalCost: Double = 0.0
)