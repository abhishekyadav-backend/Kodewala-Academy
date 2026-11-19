package com.kodewala.interface3;

public class Paython implements ICourse {

	@Override
	public int calculateCourse(int fee, int discount) {
		int totalamount = fee - discount;
		return totalamount;
	}

	@Override
	public void displayCourseName(String name) {
	  System.out.println("Course name:"+name);
	}

}
