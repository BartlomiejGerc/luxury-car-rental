package services

import models.Customer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertNull

class CustomerServiceTest {

    @Test
    fun `adding a customer successfully adds them to the list`() {
        val customerService = CustomerService()
        val customer = Customer(0, "John Smith", "0871234567", "LIC123")

        assertTrue(customerService.addCustomer(customer))
        assertEquals(1, customerService.listAllCustomers().size)
    }

    @Test
    fun `listing customers returns all added customers`() {
        val customerService = CustomerService()

        customerService.addCustomer(Customer(0, "John", "0871234567", "LIC123"))
        customerService.addCustomer(Customer(0, "Mark", "0861234567", "LIC456"))

        assertEquals(2, customerService.listAllCustomers().size)
    }

    @Test
    fun `finding a customer with a valid id returns the customer`() {
        val customerService = CustomerService()
        val customer = Customer(0, "John", "0871234567", "LIC123")

        customerService.addCustomer(customer)

        assertEquals(customer, customerService.findCustomer(customer.id))
    }

    @Test
    fun `finding a customer with an invalid id returns null`() {
        val customerService = CustomerService()

        assertNull(customerService.findCustomer(99))
    }
}