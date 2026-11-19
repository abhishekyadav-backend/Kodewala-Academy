package com.kodewala.pratice.hierarchical;

public class Developer1 extends Employee1 {
  String language;

  public Developer1(String name, String employeeId, String language) {
	super(name, employeeId);
	this.language = language;
  } 
  public void  displayDeveloper() {
	  displayEmployee();
	  System.out.println("Language:"+language);
  }
}
