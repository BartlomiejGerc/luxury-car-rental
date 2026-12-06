package services

import models.Car

class CarService {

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
}