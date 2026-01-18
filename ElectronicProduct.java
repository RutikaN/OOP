/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw.GUI;

/**
 *
 * @author rruti
 */
import java.math.BigDecimal;

public class ElectronicProduct extends Product {
    private String brandName;

    public ElectronicProduct(String productId, String productName, Category category, BigDecimal price, int availability, String brandName) {
        super(productId, productName, category, price, availability);
        this.brandName = brandName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

}