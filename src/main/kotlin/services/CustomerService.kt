package services

import models.Customer
import persistence.Serializer
import persistence.XMLSerializer
import java.io.File

/**
 * Manages customer information within the rental system.
 * Provides functionality for adding, finding, updating
 * and deleting customers.
 *
 * @property serializer Handles customer data persistence.
 */
class CustomerService(
    private val serializer: Serializer = XMLSerializer(File("customers.xml"))
) {

    private var customers = ArrayList<Customer>()
    private var lastId = 0

    private fun getId(): Int {
        return lastId++
    }

    fun addCustomer(customer: Customer): Boolean {
        customer.id = getId()
        return customers.add(customer)
    }

    fun listAllCustomers(): List<Customer> {
        return customers
    }
    fun findCustomer(id: Int): Customer? {
        return customers.find { it.id == id }
    }

    fun deleteCustomer(id: Int): Boolean {
        return customers.removeIf { it.id == id }
    }

    fun updateCustomer(id: Int, updatedCustomer: Customer): Boolean {
        val foundCustomer = findCustomer(id)

        if (foundCustomer != null) {
            foundCustomer.name = updatedCustomer.name
            foundCustomer.phoneNumber = updatedCustomer.phoneNumber
            foundCustomer.licenceNumber = updatedCustomer.licenceNumber
            return true
        }

        return false
    }
    fun store() {
        serializer.write(customers)
    }

    fun load() {
        val array = serializer.read(Array<Customer>::class.java)
        customers = array.toCollection(ArrayList())
        lastId = (customers.maxOfOrNull { it.id } ?: -1) + 1
    }
}