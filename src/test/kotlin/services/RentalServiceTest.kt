package services

import models.Car
import models.Customer
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.test.assertFalse
import kotlin.test.assertEquals
import org.junit.jupiter.api.BeforeEach
import kotlin.test.assertNull

class RentalServiceTest {

    private lateinit var carService: CarService
    private lateinit var customerService: CustomerService
    private lateinit var rentalService: RentalService

    @BeforeEach
    fun setUp() {
        carService = CarService()
        customerService = CustomerService()
        rentalService = RentalService(carService, customerService)

        carService.addCar(Car(0, "BMW", "M4", 2024, 150.0))
        customerService.addCustomer(
            Customer(0, "John", "0871234567", "LIC123")
        )
    }

    @Test
    fun `adding a valid rental returns true`() {
        assertTrue(rentalService.addRental(0, 0, 3))
        assertEquals(1, rentalService.listAllRentals().size)
    }

    @Test
    fun `rental cost is calculated correctly`() {
        rentalService.addRental(0, 0, 3)

        assertEquals(450.0, rentalService.findRental(0)?.totalCost)
    }

    @Test
    fun `adding a rental with an invalid car returns false`() {
        assertFalse(rentalService.addRental(99, 0, 3))
    }

    @Test
    fun `adding a rental with an invalid customer returns false`() {
        assertFalse(rentalService.addRental(0, 99, 3))
    }

    @Test
    fun `adding a rental with zero days returns false`() {
        assertFalse(rentalService.addRental(0, 0, 0))
    }
    @Test
    fun `updating a rental recalculates the total cost`() {
        rentalService.addRental(0, 0, 3)

        assertTrue(rentalService.updateRental(0, 5))
        assertEquals(5, rentalService.findRental(0)?.rentalDays)
        assertEquals(750.0, rentalService.findRental(0)?.totalCost)
    }

    @Test
    fun `updating a nonexistent rental returns false`() {
        assertFalse(rentalService.updateRental(99, 5))
    }

    @Test
    fun `updating a rental with negative days returns false`() {
        rentalService.addRental(0, 0, 3)

        assertFalse(rentalService.updateRental(0, -2))
    }
    @Test
    fun `deleting an existing rental removes it from the list`() {
        rentalService.addRental(0, 0, 3)

        assertTrue(rentalService.deleteRental(0))
        assertNull(rentalService.findRental(0))
    }

    @Test
    fun `deleting a nonexistent rental returns false`() {
        assertFalse(rentalService.deleteRental(99))
    }
    @Test
    fun `customers can rent multiple cars and cars can have multiple customers`() {
        carService.addCar(Car(0, "Audi", "RS6", 2024, 180.0))

        customerService.addCustomer(
            Customer(0, "Mark", "0861234567", "LIC456")
        )

        assertTrue(rentalService.addRental(0, 0, 3))
        assertTrue(rentalService.addRental(1, 0, 2))
        assertTrue(rentalService.addRental(0, 1, 4))

        assertEquals(3, rentalService.listAllRentals().size)

        assertEquals(2, rentalService.listAllRentals().count {
            it.customerId == 0
        })

        assertEquals(2, rentalService.listAllRentals().count {
            it.carId == 0
        })
    }
    @Test
    fun `car with an existing rental returns true`() {
        rentalService.addRental(0, 0, 3)

        assertTrue(rentalService.hasCarRentals(0))
    }

    @Test
    fun `car without rentals returns false`() {
        assertFalse(rentalService.hasCarRentals(0))
    }

    @Test
    fun `customer with an existing rental returns true`() {
        rentalService.addRental(0, 0, 3)

        assertTrue(rentalService.hasCustomerRentals(0))
    }

    @Test
    fun `customer without rentals returns false`() {
        assertFalse(rentalService.hasCustomerRentals(0))
    }
}