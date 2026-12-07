package services

import models.Car
import persistence.Serializer
import persistence.XMLSerializer
import java.io.File

class CarService(
    private val serializer: Serializer = XMLSerializer(File("cars.xml"))
) {

    private var cars = ArrayList<Car>()
    private var lastId = 0

    private fun getId(): Int {
        return lastId++
    }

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