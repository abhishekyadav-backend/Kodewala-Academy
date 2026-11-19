package com.kodewala.functional.pratice1;

import com.kodewala.interfacetype2.pratice.AuditReport;
import com.kodewala.interfacetype2.pratice.IAuditable2;
import com.kodewala.interfacetype2.pratice.IConfidential2;
import com.kodewala.interfacetype2.pratice.PublicReport;
import com.kodewala.interfacetype2.pratice.SalaryReport;

public class ReportProcessor {

	public void processReport(Object report) {
		 if (report instanceof IConfidential2 && report instanceof IAuditable2) {
			System.out.println("Confidential and Auditable Report");
		}
		 else if  (report instanceof IConfidential2) {
			System.out.println(" IConfidential2 Report");
		}else if (report instanceof IAuditable2) {
			System.out.println("Auditable Report");
		}else {
			System.out.println("Public Report");
		}
	}
	
	
	
	public static void main(String[] args) {

		ReportProcessor processor = new ReportProcessor();

		PublicReport p1 = new PublicReport(101, "Public Report");
		SalaryReport p2 = new SalaryReport(102, "Salary");
		AuditReport p3 = new AuditReport(103, "Audit Report");
	
		processor.processReport(p2);
		processor.processReport(p1);
		processor.processReport(p3);
	}
}
