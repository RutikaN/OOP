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

public class ClothingProduct extends Product {
    private String size;
    private String colour;

    public ClothingProduct(String productId, String productName, Category category, BigDecimal price, int availability, String size, String colour) {
        super(productId, productName, category, price, availability);
        this.size = size;
        this.colour = colour;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }


}