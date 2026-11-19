package com.kodewala.pratice;

public class StorageService {
	void uploadFile() {
		System.out.println("Uploading file...");
	}
}

class LocalStorage extends StorageService {
	@Override
	void uploadFile() {
		System.out.println("File uplode to local storage");
	}
}

class CloudeStorage extends StorageService {
	@Override
	void uploadFile() {
		System.out.println("File uplodde to colude storage ");
	}
}