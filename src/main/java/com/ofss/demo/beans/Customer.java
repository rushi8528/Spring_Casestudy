package com.ofss.demo.beans;

import jakarta.persistence.*;

@Entity
@Table(name = "CUSTOMER")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;

    private String customerName;
    private String mobile;
    private String email;
    private String address;
    private String aadharcardno;
    private String creditcardno;
    private double balance;
    private String status;
    private String password;
    private String role;
	public Customer(int customerId, String customerName, String mobile, String email, String address,
			String aadharcardno, String creditcardno, double balance, String status, String password, String role) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.mobile = mobile;
		this.email = email;
		this.address = address;
		this.aadharcardno = aadharcardno;
		this.creditcardno = creditcardno;
		this.balance = balance;
		this.status = status;
		this.password = password;
		this.role = role;
	}
	public Customer(String customerName, String mobile, String email, String address, String aadharcardno,
			String creditcardno, double balance, String status, String password, String role) {
		super();
		this.customerName = customerName;
		this.mobile = mobile;
		this.email = email;
		this.address = address;
		this.aadharcardno = aadharcardno;
		this.creditcardno = creditcardno;
		this.balance = balance;
		this.status = status;
		this.password = password;
		this.role = role;
	}
	public Customer() {
		super();
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAadharcardno() {
		return aadharcardno;
	}
	public void setAadharcardno(String aadharcardno) {
		this.aadharcardno = aadharcardno;
	}
	public String getCreditcardno() {
		return creditcardno;
	}
	public void setCreditcardno(String creditcardno) {
		this.creditcardno = creditcardno;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", mobile=" + mobile
				+ ", email=" + email + ", address=" + address + ", aadharcardno=" + aadharcardno + ", creditcardno="
				+ creditcardno + ", balance=" + balance + ", status=" + status + ", password=" + password + ", role="
				+ role + "]";
	} 

    
}
