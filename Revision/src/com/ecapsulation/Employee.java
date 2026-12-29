package com.ecapsulation;

public class Employee {

	private String id;
	private String name;
	private double salary;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {

		if (salary < 0) {
			System.out.println("Invalide salary");
		} else {
			this.salary = salary;
		}
	}

	public static void main(String[] args) {

		Employee employee = new Employee();

		employee.setId("191");
		employee.setName("Abhi");
		employee.setSalary(250000);
		//employee.setSalary(-7637);

		System.out.println("Id:" + employee.getId());
		System.out.println("Name:" + employee.getName());
		System.out.println("Id:" + employee.getSalary());
	}

}
