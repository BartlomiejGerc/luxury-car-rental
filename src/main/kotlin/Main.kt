import models.Car
import services.CarService
import models.Customer
import services.CustomerService

val carService = CarService()
val customerService = CustomerService()


fun main() {
    var option: Int?

    do {
        println(
            """
            |===========================
            |    LUXURY CAR RENTALS
            |===========================
            |1. Add car
            |2. List all cars
            |3. Find car
            |4. Update car
            |5. Delete car
            |6. Add customer
|7. List all customers
|8. Find customer
|9. Update customer
|10. Delete customer
            |0. Exit
            |===========================
        """.trimMargin()
        )

        print("Enter option: ")
        val input = readlnOrNull() ?: return
        option = input.toIntOrNull()

        when (option) {
            1 -> addCar()
            2 -> listCars()
            3 -> findCar()
            4 -> updateCar()
            5 -> deleteCar()
            6 -> addCustomer()
            7 -> listCustomers()
            8 -> findCustomer()
            9 -> updateCustomer()
            10 -> deleteCustomer()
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
    fun readCustomerDetails(): Customer? {
        print("Enter customer name: ")
        val name = readln()

        print("Enter phone number: ")
        val phoneNumber = readln()

        print("Enter licence number: ")
        val licenceNumber = readln()

        if (name.isBlank() || phoneNumber.isBlank() ||
            licenceNumber.isBlank()
        ) {
            println("Invalid customer details")
            return null
        }

        return Customer(0, name, phoneNumber, licenceNumber)
    }

    fun addCustomer() {
        val customer = readCustomerDetails()

        if (customer != null && customerService.addCustomer(customer)) {
            println("Customer added successfully")
        }
    }

    fun listCustomers() {
        val customers = customerService.listAllCustomers()

        if (customers.isEmpty()) {
            println("No customers available")
        } else {
            customers.forEach { println(it) }
        }
    }

    fun findCustomer() {
        print("Enter customer ID: ")
        val id = readln().toIntOrNull()

        val customer = if (id != null) customerService.findCustomer(id) else null

        println(customer ?: "Customer not found")
    }

    fun updateCustomer() {
        print("Enter customer ID: ")
        val id = readln().toIntOrNull()

        if (id == null || customerService.findCustomer(id) == null) {
            println("Customer not found")
            return
        }

        val updatedCustomer = readCustomerDetails()

        if (updatedCustomer != null &&
            customerService.updateCustomer(id, updatedCustomer)
        ) {
            println("Customer updated successfully")
        }
    }

    fun deleteCustomer() {
        print("Enter customer ID: ")
        val id = readln().toIntOrNull()

        if (id != null && customerService.deleteCustomer(id)) {
            println("Customer deleted successfully")
        } else {
            println("Customer not found")
        }
    }