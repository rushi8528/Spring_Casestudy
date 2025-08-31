package com.ofss.demo.beans;

public class BillResponse {
    private int customerId;
    private String customerName;
    private int billMonth;
    private int billYear;
    private double totalBillAmount;

    public BillResponse() {}

    public BillResponse(int customerId, String customerName, int billMonth, int billYear, double totalBillAmount) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.billMonth = billMonth;
        this.billYear = billYear;
        this.totalBillAmount = totalBillAmount;
    }

    // Getters and Setters
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getBillMonth() { return billMonth; }
    public void setBillMonth(int billMonth) { this.billMonth = billMonth; }

    public int getBillYear() { return billYear; }
    public void setBillYear(int billYear) { this.billYear = billYear; }

    public double getTotalBillAmount() { return totalBillAmount; }
    public void setTotalBillAmount(double totalBillAmount) { this.totalBillAmount = totalBillAmount; }
}
