package com.kodewala.constructors4;

public class ElectronicProduct extends Product {
	int warrnty;
	
	public  ElectronicProduct(String _name,int _price,String _productId) {
		
		super(_name,_price,_productId);
		this.warranty =_warranty;
	}
}


