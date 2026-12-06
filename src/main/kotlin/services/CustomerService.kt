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
}