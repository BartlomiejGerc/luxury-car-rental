package services

import models.Customer
import persistence.JSONSerializer
import persistence.XMLSerializer
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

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

    @Test
    fun `updating an existing customer changes their details`() {
        val customerService = CustomerService()
        val customer = Customer(0, "John", "0871234567", "LIC123")

        customerService.addCustomer(customer)

        val updatedCustomer = Customer(customer.id, "Mark", "0861234567", "LIC456")

        assertTrue(customerService.updateCustomer(customer.id, updatedCustomer))
        assertEquals(updatedCustomer, customerService.findCustomer(customer.id))
    }

    @Test
    fun `updating a nonexistent customer returns false`() {
        val customerService = CustomerService()
        val customer = Customer(0, "John", "0871234567", "LIC123")

        assertFalse(customerService.updateCustomer(99, customer))
    }

    @Test
    fun `deleting an existing customer removes them from the list`() {
        val customerService = CustomerService()
        val customer = Customer(0, "John", "0871234567", "LIC123")

        customerService.addCustomer(customer)

        assertTrue(customerService.deleteCustomer(customer.id))
        assertEquals(0, customerService.listAllCustomers().size)
    }

    @Test
    fun `deleting a nonexistent customer returns false`() {
        val customerService = CustomerService()

        assertFalse(customerService.deleteCustomer(99))
    }

    @Test
    fun `saving and loading empty XML collection returns no customers`() {
        val storingCustomers = CustomerService(XMLSerializer(File("test-customers.xml")))
        storingCustomers.store()

        val loadedCustomers = CustomerService(XMLSerializer(File("test-customers.xml")))
        loadedCustomers.load()

        assertTrue(loadedCustomers.listAllCustomers().isEmpty())
    }

    @Test
    fun `saving and loading customers in XML preserves data`() {
        val storingCustomers = CustomerService(XMLSerializer(File("test-customers.xml")))

        storingCustomers.addCustomer(Customer(0, "John", "0870000000", "TEST123"))
        storingCustomers.store()

        val loadedCustomers = CustomerService(XMLSerializer(File("test-customers.xml")))
        loadedCustomers.load()

        assertEquals(1, loadedCustomers.listAllCustomers().size)
        assertEquals(storingCustomers.findCustomer(0), loadedCustomers.findCustomer(0))
    }

    @Test
    fun `saving and loading empty JSON collection returns no customers`() {
        val storingCustomers = CustomerService(JSONSerializer(File("test-customers.json")))
        storingCustomers.store()

        val loadedCustomers = CustomerService(JSONSerializer(File("test-customers.json")))
        loadedCustomers.load()

        assertTrue(loadedCustomers.listAllCustomers().isEmpty())
    }

    @Test
    fun `saving and loading customers in JSON preserves data`() {
        val storingCustomers = CustomerService(JSONSerializer(File("test-customers.json")))

        storingCustomers.addCustomer(Customer(0, "John", "0870000000", "TEST123"))
        storingCustomers.store()

        val loadedCustomers = CustomerService(JSONSerializer(File("test-customers.json")))
        loadedCustomers.load()

        assertEquals(1, loadedCustomers.listAllCustomers().size)
        assertEquals(storingCustomers.findCustomer(0), loadedCustomers.findCustomer(0))
    }

    @Test
    fun `adding customer after loading assigns unique ID`() {
        val storingCustomers = CustomerService(JSONSerializer(File("test-customers.json")))

        storingCustomers.addCustomer(Customer(0, "John", "0870000000", "TEST123"))
        storingCustomers.store()

        val loadedCustomers = CustomerService(JSONSerializer(File("test-customers.json")))
        loadedCustomers.load()

        val newCustomer = Customer(0, "James", "0860000000", "TEST456")
        loadedCustomers.addCustomer(newCustomer)

        assertEquals(1, newCustomer.id)
        assertEquals(2, loadedCustomers.listAllCustomers().size)
    }
}
