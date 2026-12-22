package com.ecommerce.model;

public class Customer {
    // Private data
	private int  customerId;
	private String name;
	private String email;
	private String mobile;
	private String address;

	public Customer(Integer  customerId, String name, String email, String mobile, String address) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile() {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String Address) {
		this.address = address;
	}

	// Overriding toString()
	@Override
	public String toString() {
		return "Customer {" + "customerId='" + customerId + '\'' + ", name='" + name + '\'' + ", email='" + email + '\''
				+ ", mobile='" + mobile + '\'' + ", address='" + address + '\'' + '}';
	}

}
