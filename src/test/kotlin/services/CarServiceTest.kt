package services

import models.Car
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CarServiceTest {

    @Test
    fun `adding a car successfully adds it to the list`() {
        val carService = CarService()
        val car = Car(0, "BMW", "M4", 2024, 150.0)

        assertTrue(carService.addCar(car))
        assertEquals(1, carService.listAllCars().size)
    }
}