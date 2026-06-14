package com.example.demo.controller;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "user_orders")
public class OrderRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String userEmail;
    private String shoeName;
    private String price;
    private String customerPhone;
    private String timestamp;

    // Constructors
    public OrderRecord() {}

    public OrderRecord(String customerName, String userEmail, String shoeName, String price, String customerPhone) {
        this.customerName = customerName;
        this.userEmail = userEmail;
        this.shoeName = shoeName;
        this.price = price;
        this.customerPhone = customerPhone;
        this.timestamp = new Date().toString();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getUserEmail() { return userEmail; }
    public String getShoeName() { return shoeName; }
    public String getPrice() { return price; }
    public String getCustomerPhone() { return customerPhone; }
    public String getTimestamp() { return timestamp; }
}