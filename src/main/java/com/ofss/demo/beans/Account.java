package com.ofss.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Account_jpa")
public class Account {
	@Id
	@Column(name="ACCID")
	private int accId;
	
	@Column(name="ACCTYPE")
	private String accType;
	
	@Column(name="BALANCE")
	private double balance;
	public Account(int accId, String accType, double balance) {
		super();
		this.accId = accId;
		this.accType = accType;
		this.balance = balance;
	}
	public Account() {
		super();
	}
	public int getAccId() {
		return accId;
	}
	public void setAccId(int accId) {
		this.accId = accId;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Account [accId=" + accId + ", accType=" + accType + ", balance=" + balance + "]";
	}
}
