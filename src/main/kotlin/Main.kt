import models.Car
import services.CarService
import models.Customer
import services.CustomerService
import services.RentalService
import persistence.JSONSerializer
import java.io.File

val carService = CarService(JSONSerializer(File("cars.json")))
val customerService = CustomerService(JSONSerializer(File("customers.json")))
val rentalService = RentalService(
    carService,
    customerService,
    JSONSerializer(File("rentals.json"))
)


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
|11. Create rental
|12. List all rentals
|13. Find rental
|14. Update rental
|15. Cancel rental
|16. Search cars by brand
|17. Filter cars by price
|18. Customer rental history
|19. Total rental revenue
|20. Most popular car
|21. Save all data
|22. Load all data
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
            11 -> addRental()
            12 -> listRentals()
            13 -> findRental()
            14 -> updateRental()
            15 -> deleteRental()
            16 -> searchCars()
            17 -> filterCars()
            18 -> customerRentalHistory()
            19 -> totalRentalRevenue()
            20 -> mostPopularCar()
            21 -> save()
            22 -> load()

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

    if (id == null) {
        println("Invalid car ID")
        return
    }

    if (rentalService.hasCarRentals(id)) {
        println("Cannot delete a car with existing rentals")
    } else if (carService.deleteCar(id)) {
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

    if (id == null) {
        println("Invalid customer ID")
        return
    }

    if (rentalService.hasCustomerRentals(id)) {
        println("Cannot delete a customer with existing rentals")
    } else if (customerService.deleteCustomer(id)) {
        println("Customer deleted successfully")
    } else {
        println("Customer not found")
    }
}
        fun addRental() {
            listCars()
            print("Enter car ID: ")
            val carId = readln().toIntOrNull()

            listCustomers()
            print("Enter customer ID: ")
            val customerId = readln().toIntOrNull()

            print("Enter number of rental days: ")
            val days = readln().toIntOrNull()

            if (carId != null && customerId != null && days != null &&
                rentalService.addRental(carId, customerId, days)
            ) {
                println("Rental created successfully")
            } else {
                println("Invalid rental details")
            }
        }

        fun listRentals() {
            val rentals = rentalService.listAllRentals()

            if (rentals.isEmpty()) {
                println("No rentals available")
            } else {
                rentals.forEach { println(it) }
            }
        }

        fun findRental() {
            print("Enter rental ID: ")
            val id = readln().toIntOrNull()

            val rental = if (id != null) rentalService.findRental(id) else null

            println(rental ?: "Rental not found")
        }


        fun updateRental() {
            print("Enter rental ID: ")
            val id = readln().toIntOrNull()

            print("Enter new number of rental days: ")
            val days = readln().toIntOrNull()

            if (id != null && days != null &&
                rentalService.updateRental(id, days)
            ) {
                println("Rental updated successfully")
            } else {
                println("Unable to update rental")
            }
        }

        fun deleteRental() {
            print("Enter rental ID: ")
            val id = readln().toIntOrNull()

            if (id != null && rentalService.deleteRental(id)) {
                println("Rental cancelled successfully")
            } else {
                println("Rental not found")
            }
        }
            fun searchCars() {
                print("Enter car brand: ")
                val brand = readln()

                val cars = carService.searchByBrand(brand)

                if (cars.isEmpty()) {
                    println("No matching cars found")
                } else {
                    cars.forEach { println(it) }
                }
            }

            fun filterCars() {
                print("Enter maximum daily rental price: ")
                val price = readln().toDoubleOrNull()

                if (price == null || !price.isFinite() || price <= 0) {
                    println("Invalid price")
                    return
                }

                val cars = carService.filterByPrice(price)

                if (cars.isEmpty()) {
                    println("No cars within your budget")
                } else {
                    cars.forEach { println(it) }
                }
            }

            fun customerRentalHistory() {
                listCustomers()

                print("Enter customer ID: ")
                val id = readln().toIntOrNull()

                if (id == null || customerService.findCustomer(id) == null) {
                    println("Customer not found")
                    return
                }

                val rentals = rentalService.customerRentalHistory(id)

                if (rentals.isEmpty()) {
                    println("Customer has no rental history")
                } else {
                    rentals.forEach { println(it) }
                }
            }

            fun totalRentalRevenue() {
                println("Total booked revenue: €${rentalService.totalRentalRevenue()}")
            }

            fun mostPopularCar() {
                println("Most popular car: ${rentalService.mostPopularCar()}")
            }
fun save() {
    try {
        carService.store()
        customerService.store()
        rentalService.store()
        println("All data saved successfully")
    } catch (e: Exception) {
        System.err.println("Error writing to file: $e")
    }
}

fun load() {
    try {
        carService.load()
        customerService.load()
        rentalService.load()
        println("All data loaded successfully")
    } catch (e: Exception) {
        System.err.println("Error reading from file: $e")
    }
}

