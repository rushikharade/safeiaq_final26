package com.survey.entity;

import java.time.LocalDateTime;


import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;





@Entity
public class Presenty {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String empName;
    
    private boolean presentyStatus;

    private LocalDateTime startTime;
     
    private String image ;
   
    
    
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

//    @ManyToOne
//    @JoinColumn(name = "employee_id")
//    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    private Employee employee;
    
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}


	public boolean getPresentyStatus() {
		return presentyStatus;
	}

	public void setPresentyStatus(boolean presentyStatus) {
		this.presentyStatus = presentyStatus;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
  

	public Presenty(int id, String empName, boolean presentyStatus, LocalDateTime startTime, String image, User user,
			Employee employee) {
		super();
		this.id = id;
		this.empName = empName;
		this.presentyStatus = presentyStatus;
		this.startTime = startTime;
		this.image = image;
		this.user = user;
		this.employee = employee;
	}

	public Presenty() {
		super();
	}

	
	public void setStartTime() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String toString() {
		return "Presenty [id=" + id + ", empName=" + empName + ", presentyStatus=" + presentyStatus + ", startTime="
				+ startTime + ", image=" + image + ", user=" + user + ", employee=" + employee + ", getId()=" + getId()
				+ ", getUser()=" + getUser() + ", getEmployee()=" + getEmployee() + ", getEmpName()=" + getEmpName()
				+ ", getPresentyStatus()=" + getPresentyStatus() + ", getStartTime()=" + getStartTime()
				+ ", getImage()=" + getImage() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

   
	
   
    
}
