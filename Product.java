/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw.GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.math.BigDecimal;

public abstract class Product {

    private String productId;
    private String productName;
    private Category category;
    private BigDecimal price;
    private int availability;


    public Product(String productId, String productName, Category category, BigDecimal price, int availability) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.availability = availability;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getAvailability() {
        return availability;
    }

    public void setAvailability(int availability) {
        this.availability = availability;
    }


    @Override
    public String toString() {
        return  "ProductId: " + productId + '\n' +
                "ProductName: " + productName + '\n' +
                "Category: " + category+ '\n' +
                "Price: " + price + '\n' +
                "Availability: " + availability;
    }
}