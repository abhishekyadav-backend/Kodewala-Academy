package com.ecommerce.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.ecommerce.model.Order;

public class OrderRepository {

	private Map<Integer, Order> orders = new HashMap<>();

	public void addOrder(Order order) {
		orders.put(order.getOrderId(), order);
	}

	public Order findOrderById(int orderId) {
		return orders.get(orderId);
	}

	public Collection<Order> getAllOrders() {
		return orders.values();
	}

	public Collection<Order> findOrdersByCustomerId(int customerId) {

		Map<Integer, Order> customerOrders = new HashMap<Integer, Order>();

		for (Order order : orders.values()) {

			if (order.getOrderId() == customerId) {

				customerOrders.put(order.getOrderId(), order);

			}
		}
		return customerOrders.values();
	}

	public boolean deleteOrder(int orderId) {

		Order order = orders.remove(orderId);

		return order != null;

	}

	public boolean existsById(int orderId) {
		return orders.containsKey(orderId);
	}

	public boolean updateOrderStatus(int orderId, String newStatus) {

		Order order = orders.get(orderId);

		if (order != null) {
			order.setOrderStatus(newStatus);
			return true;
		}

		return false;
	}

}
