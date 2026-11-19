package com.kodewala.string;

public class QueryGenerator {
	public StringBuilder generateQuery(int salary, StringBuilder empID) {

		StringBuilder query = new StringBuilder("select *from employee");
		if (salary > 0) {
			query.append("where salary =" + salary + ";");
		} else if (empID != null) {
			query.append("where empID+" + empID + ";");

		} else {
			query.append(";");
		}
		return query;
	}
}