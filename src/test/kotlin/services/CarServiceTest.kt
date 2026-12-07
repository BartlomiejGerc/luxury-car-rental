package services

import models.Car
import persistence.JSONSerializer
import persistence.XMLSerializer
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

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

    @Test
    fun `saving and loading empty XML collection returns no cars`() {
        val storingCars = CarService(XMLSerializer(File("test-cars.xml")))
        storingCars.store()

        val loadedCars = CarService(XMLSerializer(File("test-cars.xml")))
        loadedCars.load()

        assertTrue(loadedCars.listAllCars().isEmpty())
    }

    @Test
    fun `saving and loading cars in XML preserves data`() {
        val storingCars = CarService(XMLSerializer(File("test-cars.xml")))

        storingCars.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        storingCars.addCar(Car(0, "Audi", "RS6", 2025, 200.0))
        storingCars.store()

        val loadedCars = CarService(XMLSerializer(File("test-cars.xml")))
        loadedCars.load()

        assertEquals(2, loadedCars.listAllCars().size)
        assertEquals(storingCars.findCar(0), loadedCars.findCar(0))
        assertEquals(storingCars.findCar(1), loadedCars.findCar(1))
    }

    @Test
    fun `saving and loading empty JSON collection returns no cars`() {
        val storingCars = CarService(JSONSerializer(File("test-cars.json")))
        storingCars.store()

        val loadedCars = CarService(JSONSerializer(File("test-cars.json")))
        loadedCars.load()

        assertTrue(loadedCars.listAllCars().isEmpty())
    }

    @Test
    fun `saving and loading cars in JSON preserves data`() {
        val storingCars = CarService(JSONSerializer(File("test-cars.json")))

        storingCars.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        storingCars.addCar(Car(0, "Audi", "RS6", 2025, 200.0))
        storingCars.store()

        val loadedCars = CarService(JSONSerializer(File("test-cars.json")))
        loadedCars.load()

        assertEquals(2, loadedCars.listAllCars().size)
        assertEquals(storingCars.findCar(0), loadedCars.findCar(0))
        assertEquals(storingCars.findCar(1), loadedCars.findCar(1))
    }

    @Test
    fun `adding car after loading assigns unique ID`() {
        val storingCars = CarService(JSONSerializer(File("test-cars.json")))

        storingCars.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        storingCars.addCar(Car(0, "Audi", "RS6", 2025, 200.0))
        storingCars.store()

        val loadedCars = CarService(JSONSerializer(File("test-cars.json")))
        loadedCars.load()

        val newCar = Car(0, "Porsche", "911", 2025, 250.0)
        loadedCars.addCar(newCar)

        assertEquals(2, newCar.id)
        assertEquals(3, loadedCars.listAllCars().size)
    }
}
