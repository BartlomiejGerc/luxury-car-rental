import models.Car
import services.CarService

val carService = CarService()


fun main() {
    var option: Int?

    do {
        println("""
            |===========================
            |    LUXURY CAR RENTALS
            |===========================
            |1. Add car
            |2. List all cars
            |3. Find car
            |4. Update car
            |5. Delete car
            |0. Exit
            |===========================
        """.trimMargin())

        print("Enter option: ")
        val input = readlnOrNull() ?: return
        option = input.toIntOrNull()

        when (option) {
            1 -> addCar()
            2 -> listCars()
            3 -> findCar()
            4 -> updateCar()
            5 -> deleteCar()
            0 -> println("Goodbye!")
            else -> println("Invalid option")
        }

    } while (option != 0)
}
fun readCarDetails(): Car? {
    print("Enter brand: ")
    val brand = readln()

    print("Enter model: ")
    val model = readln()

    print("Enter year: ")
    val year = readln().toIntOrNull()

    print("Enter daily rental rate: ")
    val dailyRate = readln().toDoubleOrNull()

    if (brand.isBlank() || model.isBlank() ||
        year == null || year <= 0 ||
        dailyRate == null || !dailyRate.isFinite() || dailyRate <= 0
    ) {
        println("Invalid car details")
        return null
    }

    return Car(0, brand, model, year, dailyRate)
}

fun addCar() {
    val car = readCarDetails()

    if (car != null && carService.addCar(car)) {
        println("Car added successfully")
    }
}

fun listCars() {
    val cars = carService.listAllCars()

    if (cars.isEmpty()) {
        println("No cars available")
    } else {
        cars.forEach { println(it) }
    }
}

fun findCar() {
    print("Enter car ID: ")
    val id = readln().toIntOrNull()

    val car = if (id != null) carService.findCar(id) else null

    println(car ?: "Car not found")
}

fun updateCar() {
    print("Enter car ID: ")
    val id = readln().toIntOrNull()

    if (id == null || carService.findCar(id) == null) {
        println("Car not found")
        return
    }

    val updatedCar = readCarDetails()

    if (updatedCar != null && carService.updateCar(id, updatedCar)) {
        println("Car updated successfully")
    }
}

fun deleteCar() {
    print("Enter car ID: ")
    val id = readln().toIntOrNull()

    if (id != null && carService.deleteCar(id)) {
        println("Car deleted successfully")
    } else {
        println("Car not found")
    }
}