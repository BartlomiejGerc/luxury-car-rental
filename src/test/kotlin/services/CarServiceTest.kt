package services

import models.Car
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertNull

class CarServiceTest {

    @Test
    fun `adding a car successfully adds it to the list`() {
        val carService = CarService()
        val car = Car(0, "BMW", "M4", 2024, 150.0)

        assertTrue(carService.addCar(car))
        assertEquals(1, carService.listAllCars().size)
    }
    @Test
    fun `listing cars returns all added cars`() {
        val carService = CarService()

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        carService.addCar(Car(0, "Audi", "RS6", 2023, 180.0))

        assertEquals(2, carService.listAllCars().size)
    }

    @Test
    fun `finding a car with a valid id returns the car`() {
        val carService = CarService()
        val car = Car(0, "BMW", "M4", 2024, 150.0)

        carService.addCar(car)

        assertEquals(car, carService.findCar(car.id))
    }

    @Test
    fun `finding a car with an invalid id returns null`() {
        val carService = CarService()

        assertNull(carService.findCar(99))
    }
}