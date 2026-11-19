package com.kodewala.interfacetype2.pratice;

public class DocumentProcessor {

	public void processDocument(Object document) {

		if (document instanceof IConfidential) {

			System.out.println("Confidential Doucument Detected");
			if (document instanceof SalaryDocument) {

				SalaryDocument salaryDocument = (SalaryDocument) document;
				salaryDocument.displaySalaryDetails();
			}
		}else {
			
			System.out.println("Public Document Detected");
			if(document instanceof PublicNotice) {
				PublicNotice notice =  (PublicNotice)document;
				
				notice.displayNotice();
			}
		}
	}

	public static void main(String[] args) {

		DocumentProcessor processor = new DocumentProcessor();

		SalaryDocument salaryDocument = new SalaryDocument("Abhishek", 50000);

		PublicNotice notice = new PublicNotice("Offical will remain closed on Sunday");

		processor.processDocument(salaryDocument);
		processor.processDocument(notice);
	}
}
