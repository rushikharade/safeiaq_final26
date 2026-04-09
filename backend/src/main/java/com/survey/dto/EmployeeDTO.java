package com.survey.dto;


/**
 * @author Aditya Wakle
 * working fine
 * @return
 */
public class EmployeeDTO {

	private int id;

	private String empName;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public EmployeeDTO(int id, String empName) {
		super();
		this.id = id;
		this.empName = empName;
	}

	public EmployeeDTO() {
		super();
	}
	
	
}
