package com.kodewala.collection.treemap;
	public class Employee implements Comparable<Employee> {
		
		String name;
		String id;
		public Employee(String name, String id) {
			super();
			this.name = name;
			this.id = id;
		}
		@Override
		public int compareTo(Employee e) {
			
			return this.name.compareTo(e.name);
		}
		
		@Override
		public String toString() {
			return "Employee [name=" + name + ", id=" + id + "]";
		}
	}
	

