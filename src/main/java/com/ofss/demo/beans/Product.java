package com.ofss.demo.beans;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCT")
public class Product {

    @Id
    private String productCode;

    private String productName;
    private String productType;
    private String brandName;
    private double unitPrice;

    // Constructors
    public Product() {}

    public Product(String productCode, String productName, String productType,
                   String brandName, double unitPrice) {
        this.productCode = productCode;
        this.productName = productName;
        this.productType = productType;
        this.brandName = brandName;
        this.unitPrice = unitPrice;
    }

    // Getters and Setters
    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

	@Override
	public String toString() {
		return "Product [productCode=" + productCode + ", productName=" + productName + ", productType=" + productType
				+ ", brandName=" + brandName + ", unitPrice=" + unitPrice + "]";
	}
    
    
}
