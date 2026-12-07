package models

data class Rental(
    var id: Int,
    var carId: Int,
    var customerId: Int,
    var rentalDays: Int,
    var totalCost: Double
)