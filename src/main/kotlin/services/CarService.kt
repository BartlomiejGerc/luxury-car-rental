package services

import models.Car
import persistence.Serializer
import persistence.XMLSerializer
import java.io.File

/**
 * Manages the cars available in the luxury car rental system.
 * Provides functionality for adding, updating, deleting,
 * searching and filtering cars.
 *
 * @property serializer Handles the saving and loading of car data.
 */
class CarService(
    private val serializer: Serializer = XMLSerializer(File("cars.xml"))
) {

    private var cars = ArrayList<Car>()
    private var lastId = 0

    private fun getId(): Int {
        return lastId++
    }
    /**
     * Adds a car to the collection and assigns it a unique ID.
     *
     * @param car The car to be added.
     * @return True if the car was added successfully.
     */
    fun addCar(car: Car): Boolean {
        car.id = getId()
        return cars.add(car)
    }

    fun listAllCars(): List<Car> {
        return cars
    }


    fun findCar(id: Int): Car? {
        return cars.find { it.id == id }
    }

    fun deleteCar(id: Int): Boolean {
        return cars.removeIf { it.id == id }
    }

    fun updateCar(id: Int, updatedCar: Car): Boolean {
        val foundCar = findCar(id)

        if (foundCar != null) {
            foundCar.brand = updatedCar.brand
            foundCar.model = updatedCar.model
            foundCar.year = updatedCar.year
            foundCar.dailyRate = updatedCar.dailyRate
            return true
        }

        return false
    }
    fun searchByBrand(brand: String): List<Car> {
        return cars.filter {
            it.brand.contains(brand, ignoreCase = true)
        }
    }
    /**
     * Filters cars based on their daily rental price.
     *
     * @param maxPrice The maximum daily rental price.
     * @return A list of cars within the specified budget.
     */
    fun filterByPrice(maxPrice: Double): List<Car> {
        return cars.filter {
            it.dailyRate <= maxPrice
        }
    }

    fun store() {
        serializer.write(cars)
    }

    fun load() {
        val array = serializer.read(Array<Car>::class.java)
        cars = array.toCollection(ArrayList())
        lastId = (cars.maxOfOrNull { it.id } ?: -1) + 1
    }
}