package services

import models.Car
import models.Customer
import org.junit.jupiter.api.BeforeEach
import persistence.JSONSerializer
import persistence.XMLSerializer
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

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
            Customer(0, "John", "0871234567", "LIC123"),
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
            Customer(0, "Mark", "0861234567", "LIC456"),
        )

        assertTrue(rentalService.addRental(0, 0, 3))
        assertTrue(rentalService.addRental(1, 0, 2))
        assertTrue(rentalService.addRental(0, 1, 4))

        assertEquals(3, rentalService.listAllRentals().size)

        assertEquals(
            2,
            rentalService.listAllRentals().count {
                it.customerId == 0
            },
        )

        assertEquals(
            2,
            rentalService.listAllRentals().count {
                it.carId == 0
            },
        )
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

    @Test
    fun `customer rental history returns their bookings`() {
        rentalService.addRental(0, 0, 3)
        rentalService.addRental(0, 0, 5)

        assertEquals(2, rentalService.customerRentalHistory(0).size)
    }

    @Test
    fun `customer without rentals has an empty history`() {
        assertTrue(rentalService.customerRentalHistory(0).isEmpty())
    }

    @Test
    fun `total rental revenue is calculated correctly`() {
        rentalService.addRental(0, 0, 3)
        rentalService.addRental(0, 0, 2)

        assertEquals(750.0, rentalService.totalRentalRevenue())
    }

    @Test
    fun `total revenue without rentals is zero`() {
        assertEquals(0.0, rentalService.totalRentalRevenue())
    }

    @Test
    fun `most popular car returns the most frequently rented car`() {
        carService.addCar(Car(0, "Audi", "RS6", 2024, 180.0))

        rentalService.addRental(0, 0, 3)
        rentalService.addRental(0, 0, 2)
        rentalService.addRental(1, 0, 4)

        assertEquals("BMW M4", rentalService.mostPopularCar())
    }

    @Test
    fun `saving and loading empty XML collection returns no rentals`() {
        val storingRentals =
            RentalService(
                carService,
                customerService,
                XMLSerializer(File("test-rentals.xml")),
            )

        storingRentals.store()

        val loadedRentals =
            RentalService(
                carService,
                customerService,
                XMLSerializer(File("test-rentals.xml")),
            )

        loadedRentals.load()

        assertTrue(loadedRentals.listAllRentals().isEmpty())
    }

    @Test
    fun `saving and loading rentals in XML preserves data`() {
        val storingRentals =
            RentalService(
                carService,
                customerService,
                XMLSerializer(File("test-rentals.xml")),
            )

        storingRentals.addRental(0, 0, 3)
        storingRentals.store()

        val loadedRentals =
            RentalService(
                carService,
                customerService,
                XMLSerializer(File("test-rentals.xml")),
            )

        loadedRentals.load()

        assertEquals(1, loadedRentals.listAllRentals().size)
        assertEquals(storingRentals.findRental(0), loadedRentals.findRental(0))
    }

    @Test
    fun `saving and loading empty JSON collection returns no rentals`() {
        val storingRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        storingRentals.store()

        val loadedRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        loadedRentals.load()

        assertTrue(loadedRentals.listAllRentals().isEmpty())
    }

    @Test
    fun `saving and loading rentals in JSON preserves data`() {
        val storingRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        storingRentals.addRental(0, 0, 3)
        storingRentals.store()

        val loadedRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        loadedRentals.load()

        assertEquals(1, loadedRentals.listAllRentals().size)
        assertEquals(storingRentals.findRental(0), loadedRentals.findRental(0))
        assertEquals(450.0, loadedRentals.totalRentalRevenue())
    }

    @Test
    fun `adding rental after loading assigns unique ID`() {
        val storingRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        storingRentals.addRental(0, 0, 3)
        storingRentals.store()

        val loadedRentals =
            RentalService(
                carService,
                customerService,
                JSONSerializer(File("test-rentals.json")),
            )

        loadedRentals.load()

        assertTrue(loadedRentals.addRental(0, 0, 2))
        assertEquals(2, loadedRentals.listAllRentals().size)
        assertEquals(1, loadedRentals.listAllRentals().last().id)
    }
}
