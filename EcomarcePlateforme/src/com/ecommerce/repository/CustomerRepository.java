package com.ecommerce.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.ecommerce.model.Customer;

public class CustomerRepository {

	private Map<Integer, Customer> customers = new HashMap<>();

	public void addCustomer(Customer customer) {
		customers.put(customer.getCustomerId(), customer);
	}

	public Customer findCustomerById(int customerId) {
		return customers.get(customerId);

	}

	public Collection<Customer> getAllCustomers() {
		return customers.values();
	}

	public boolean updateAddress(int customerId, String address) {
		
		Customer  customer = customers.get(customerId);
		
		if (customer != null) {
			customer.setAddress(address);
			return true;
		}
		return false;
		
	}

	public boolean deleteCustomer(int customerId) { 
		
		Customer customer = customers.remove(customerId);
		
		return customer !=null;
	}

	public boolean existsById(int customerId) {
		return customers.containsKey(customerId);
	}

	public boolean existsByEmail(String email) {
		for (Customer customer : customers.values()) {

			if (customer.getEmail().equalsIgnoreCase(email)) {
				return true;
			}
		}
		return false;
	}
}
