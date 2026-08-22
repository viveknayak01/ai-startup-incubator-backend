package com.startupincubator.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "investors")
public class Investor {

    @Id
    private String id;

    private String name;
    private String company;
    private String industry;
    private String investmentAmount;
    private String email;
    private String phone;
    private String image;

    // Default Constructor
    public Investor() {
    }

    // Parameterized Constructor
    public Investor(String id, String name, String company, String industry,
                    String investmentAmount, String email, String phone, String image) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.industry = industry;
        this.investmentAmount = investmentAmount;
        this.email = email;
        this.phone = phone;
        this.image = image;
    }

    // Getters and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getInvestmentAmount() {
        return investmentAmount;
    }

    public void setInvestmentAmount(String investmentAmount) {
        this.investmentAmount = investmentAmount;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Investor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", company='" + company + '\'' +
                ", industry='" + industry + '\'' +
                ", investmentAmount='" + investmentAmount + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", image='" + image + '\'' +
                '}';
    }
}