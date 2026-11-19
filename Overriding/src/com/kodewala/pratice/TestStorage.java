package com.kodewala.pratice;

public class TestStorage {
 public static void main(String[] args) {
	 
	 StorageService  service1 = new LocalStorage();
	 StorageService  service2 = new CloudeStorage();
	 
	 service1.uploadFile();
	 service2.uploadFile();
}
}
