package com.survey.entity;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="employee_info")

public class Employee {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="employee_id")
	private long id ; 
	
	private String empName; 
	private String  empNo;
	private long mobileNo;
	private String otherDetails;
	private String team_no;
	
	
    @OneToMany(mappedBy = "employee")
    private List<Presenty> presenties;
    
    
	public String getTeam_no() {
		return team_no;
	}
	public void setTeam_no(String team_no) {
		this.team_no = team_no;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpNo() {
		return empNo;
	}
	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	public String getOtherDetails() {
		return otherDetails;
	}
	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}
	public Employee(long id, String empName, String empNo, long mobileNo, String otherDetails, String team_no) {
		super();
		this.id = id;
		this.empName = empName;
		this.empNo = empNo;
		this.mobileNo = mobileNo;
		this.otherDetails = otherDetails;
		this.team_no = team_no;
	}
	public Employee() {
		super();
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id;
	}
	

	
	
}
