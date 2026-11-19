package com.kodewala.pratice.hierarchical;

public class Tester1 extends Employee1 {
    String  testingTool;

	public Tester1(String name, String employeeId, String testingTool) {
		super(name, employeeId);
		this.testingTool = testingTool;
	}
    public void  displayTester() {
    	displayEmployee();
    	System.out.println("Testing Tool:"+testingTool );
    }
}
