package com.example.demo.entity;


import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;



@Entity
public class Employee {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
	
	@Column(name="Employee_Name", length = 100)
	@NotNull
	@Size(min = 3,max = 100,message="Employee Name must be between 3 to 100 characters")
	private String employeeName;
	
	
	@Email(message="Please provide a valid email")
	@NotNull(message = "Email is required")
	@NotBlank(message = "Email is required")
	private String email;
	
	
	@Pattern(regexp = "^(M | F)$",message = "Gender is required ")
	//@NotBlank
	//@NotNull(message = "Gender is required")
	private String gender;
	
	
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$",message = "Date of birth is required ")
	@NotNull(message = "Date of birth  is required")
	private String dateOfBirth;
	
	
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$",message = "join date is required ")
	@NotNull(message = "join date is required")
	private String joinDate;
	
	
	@Pattern(regexp = "^[6-9]\\d{9}$",message = "Mobile number must be start with 6 to 9and length should be 9 ")
	private String mobileNumber;
	
	
	@Pattern(regexp = "^\\d{12}$",message = "Adhar number must be 12 char ")
	private String aadhaarNumber;
	
	
	@Pattern(regexp = "^\\d{9,18}$",message = "Account number must be 9 to 18 digit ")
	private String accountNumber;
	
	@NotNull(message = "department name  is required")
	@Size(min = 2,max = 100,message="department Name must be between 2 to 100 characters")
	@NotBlank(message = "department is required")
	private String department;
	
	private String designation;
	
	@Size(min = 2,max = 100,message="previouscompany Name must be between 2 to 100 characters")
	private String previousCompany;
	
	@Pattern(regexp = "^\\d{22}$",message = "pfnumber must be 22 char ")
	private String pfNumber;
	
	private Double salary;
	
	 
	@Size(min = 10,max = 1000,message="currentAddress must be between 10 to 1000 characters")  
	private String currentAddress;
	 
	
	@Size(min = 10,max = 1000,message="parmanentaddress Name must be between 2 to 100 characters")
	private String permanrntAddress;
	
	private boolean active = true;
	@CreationTimestamp
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	private LocalDateTime updatedDate;
	private String password;
	
	
	@NotNull(message = "role  is required")
	@Size(min = 3,max = 10,message="role must be between 3 to 10 characters")
	private String role;

	public Employee() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(String joinDate) {
		this.joinDate = joinDate;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getPreviousCompany() {
		return previousCompany;
	}

	public void setPreviousCompany(String previousCompany) {
		this.previousCompany = previousCompany;
	}

	public String getPfNumber() {
		return pfNumber;
	}

	public void setPfNumber(String pfNumber) {
		this.pfNumber = pfNumber;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getCurrentAddress() {
		return currentAddress;
	}

	public void setCurrentAddress(String currentAddress) {
		this.currentAddress = currentAddress;
	}

	public String getPermanrntAddress() {
		return permanrntAddress;
	}

	public void setPermanrntAddress(String permanrntAddress) {
		this.permanrntAddress = permanrntAddress;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", employeeName=" + employeeName + ", email=" + email + ", gender=" + gender
				+ ", dateOfBirth=" + dateOfBirth + ", joinDate=" + joinDate + ", mobileNumber=" + mobileNumber
				+ ", aadhaarNumber=" + aadhaarNumber + ", accountNumber=" + accountNumber + ", department=" + department
				+ ", designation=" + designation + ", previousCompany=" + previousCompany + ", pfNumber=" + pfNumber
				+ ", salary=" + salary + ", currentAddress=" + currentAddress + ", permanrntAddress=" + permanrntAddress
				+ ", active=" + active + "]";
	}
	
	

}
