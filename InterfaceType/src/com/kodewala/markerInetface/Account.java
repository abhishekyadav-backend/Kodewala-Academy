package com.kodewala.markerInetface;

public class Account implements Cloneable // giving permission so that obj of the class can be copied/ clone
{
  String name;
  String address;
  String accNo;
  public Account(String name, String address, String accNo) {
	super();
	this.name = name;
	this.address = address;
	this.accNo = accNo;
  }
  
  @Override
  public Object clone() throws CloneNotSupportedException
  {
	  return super.clone();
  }
}
