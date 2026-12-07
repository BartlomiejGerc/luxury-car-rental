package services

import models.Car
import models.Customer
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.test.assertFalse
import kotlin.test.assertEquals
import org.junit.jupiter.api.BeforeEach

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
}