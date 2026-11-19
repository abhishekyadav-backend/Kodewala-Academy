package com.kodwala.clone;

public class DocumentService {
    
	public void processDocument(Object document ) {
		if (document instanceof IMarkerDocument) {
			System.out.println("Protected Document");
		} else {
			System.out.println("Public Document");
		}
	}
	public static void main(String[] args) {
		
		DocumentService service = new DocumentService();
		
		ConfidentialDocument document = new ConfidentialDocument(101, "Salary Report");
		
		PublicDocument  publicDocument = new PublicDocument(1023,"Comapany Bronchure");
		
		RestrictedDocument  restrictedDocument = new RestrictedDocument(104,"Company Policy");
		
		System.out.print("Confident Document:");
		service.processDocument(document);
		
		System.out.print("public Document:");
		service.processDocument(publicDocument);
		
		System.out.print("Restricted Document:");
		service.processDocument(restrictedDocument);
	}
}
