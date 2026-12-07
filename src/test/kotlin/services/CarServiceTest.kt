package services

import models.Car
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertNull
import kotlin.test.assertFalse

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
    @Test
    fun `updating an existing car changes its details`() {
        val carService = CarService()
        val car = Car(0, "BMW", "M4", 2024, 150.0)

        carService.addCar(car)

        val updatedCar = Car(car.id, "Audi", "RS6", 2025, 200.0)

        assertTrue(carService.updateCar(car.id, updatedCar))
        assertEquals(updatedCar, carService.findCar(car.id))
    }

    @Test
    fun `updating a nonexistent car returns false`() {
        val carService = CarService()
        val car = Car(0, "Audi", "RS6", 2024, 180.0)

        assertFalse(carService.updateCar(99, car))
    }

    @Test
    fun `deleting an existing car removes it from the list`() {
        val carService = CarService()
        val car = Car(0, "BMW", "M4", 2024, 150.0)

        carService.addCar(car)

        assertTrue(carService.deleteCar(car.id))
        assertEquals(0, carService.listAllCars().size)
    }

    @Test
    fun `deleting a nonexistent car returns false`() {
        val carService = CarService()

        assertFalse(carService.deleteCar(99))
    }
    @Test
    fun `searching by brand returns matching cars`() {
        val carService = CarService()

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        carService.addCar(Car(0, "Audi", "RS6", 2023, 180.0))

        assertEquals(1, carService.searchByBrand("BMW").size)
    }

    @Test
    fun `searching by brand ignores capital letters`() {
        val carService = CarService()

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))

        assertEquals(1, carService.searchByBrand("bmw").size)
    }

    @Test
    fun `searching for an unknown brand returns no cars`() {
        val carService = CarService()

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))

        assertTrue(carService.searchByBrand("Ferrari").isEmpty())
    }

    @Test
    fun `filtering by price returns cars within budget`() {
        val carService = CarService()

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        carService.addCar(Car(0, "Audi", "RS6", 2023, 180.0))
        carService.addCar(Car(0, "Lamborghini", "Urus", 2024, 500.0))

        assertEquals(2, carService.filterByPrice(200.0).size)
    }
}