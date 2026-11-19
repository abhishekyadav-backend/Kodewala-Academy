package com.kodewala.interfacetype2.pratice;

public class SalaryReport implements IConfidential2, IApprovedPayment2 {
   
	int reportId;
	String reportName;
	public SalaryReport(int reportId, String reportName) {
		super();
		this.reportId = reportId;
		this.reportName = reportName;
	}
	
}
