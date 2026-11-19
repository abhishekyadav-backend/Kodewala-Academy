package com.kodwala.clone;

public class ConfidentialDocument  implements IMarkerDocument{
  
	int documentId;
	String documentName;
	public ConfidentialDocument(int documentId, String documentName) {
		super();
		this.documentId = documentId;
		this.documentName = documentName;
	}
	
	
}
