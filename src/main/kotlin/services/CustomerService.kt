package services

import models.Customer

class CustomerService {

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
}