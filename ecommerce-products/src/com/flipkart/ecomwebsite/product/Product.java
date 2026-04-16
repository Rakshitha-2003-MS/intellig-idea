package com.flipkart.ecomwebsite.product;

public class Product {

    private int uniqueId;
    private String name;
    private String mfgDate;
    private double cost;
    private String seller;
    private int warrantyYears;
    private boolean warrantyExpired;
    private String originCountry;

    public void setUniqueId(int uniqueId) {
        this.uniqueId = uniqueId;
    }

    public int getUniqueId() {
        return uniqueId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMfgDate(String mfgDate) {
        this.mfgDate = mfgDate;
    }

    public String getMfgDate() {
        return mfgDate;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getCost() {
        return cost;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public String getSeller() {
        return seller;
    }

    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    public void setWarrantyExpired(boolean warrantyExpired) {
        this.warrantyExpired = warrantyExpired;
    }

    public boolean isWarrantyExpired() {
        return warrantyExpired;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public String getOriginCountry() {
        return originCountry;
    }
}
