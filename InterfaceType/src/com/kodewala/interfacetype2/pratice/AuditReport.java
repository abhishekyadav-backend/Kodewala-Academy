package com.kodewala.interfacetype2.pratice;

public class AuditReport implements IAuditable2 {
    
	int reportId;
	String reportName;
	public AuditReport(int reportId, String reportName) {
		super();
		this.reportId = reportId;
		this.reportName = reportName;
	}
	
}
