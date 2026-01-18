/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

/**
 *
 * @author rruti
 */
public class Clothing extends Product{
    private String size;
    private String color;

    
    //Constructor 
    public Clothing(String productId, String productName, int availableItems, double price, String size, String color) {
        super(productId, productName, availableItems, price);
        this.size = size;
        this.color = color;
    }

    
    //Getter and setter 
    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    public void displayInfo() {
        System.out.println("Product ID: " + getProductId() + "" + getProductName() + "");
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Available Items: " + getAvailableItems());
        System.out.println("Price: £" + getPrice());
        
        
    }

    
    
    public String getProductType() {
        return "Clothing";
    }
    
    @Override
    public String toCSV() {
        
        return super.toCSV() + String.format(",%s,%s", size, color);
    }

    
    public static Product fromCSV(String csv) {
        Clothing clothing = new Clothing("ID456", "Shirt", 20, 45.00, "S", "Blue");
        String[] parts = csv.split(",");
        if (parts.length != 6) {
            return null; // Invalid CSV format
        }

        // Set clothing-specific attributes
        clothing.setSize(parts[4]);
        clothing.setColor(parts[5]);

        // Set common attributes using the superclass method
        Product.fromCSV(csv);

        return clothing;
    }


    
    
}
