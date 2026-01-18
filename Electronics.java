

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

/**
 *
 * @author rruti
 */
public class Electronics extends Product {
    private String brand;
    private int warrantyPeriod;
    
    
    //constructor
    public Electronics(String productId, String productName,int avaialbleItems, double price, String brand, int warrantyPeriod){
        super(productId, productName,avaialbleItems, price);
        this.brand=brand;
        this.warrantyPeriod = warrantyPeriod;
    }
    
    
    //GETTER AND SETTER METHODS
    public String getBrand(){
        return brand;
    }
    
    public int getWarrantyPeriod(){
        return warrantyPeriod;
    }
    
    public void setBrand(String brand){
        this.brand= brand;
    }
    
    public void setWarrantyPeriod(int warrantyPeriod){
        this.warrantyPeriod = warrantyPeriod;
    }
    
    public void displayInfo(){
        System.out.println("Product ID: " + getProductId() + "" + getProductName() + "");
        System.out.println("Brand: " + brand);
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
        System.out.println("Available Items: " +getAvailableItems());
        System.out.println("Price: £" + getPrice());
        System.out.println();
    }
    
    
    public String getProductType(){
        return "Electronics";
    }
    
    @Override
    public String toCSV(){
        return super.toCSV() + String.format(",%s, %d", brand, warrantyPeriod);
        
    }
    
    public static Product fromCSV (String csv){
        //public Electronics(){
        Electronics electronics = new Electronics("ID123", "Laptop", 10, 499.99, "HP", 12);
        String[] parts =csv.split(",");
        if (parts.length != 6){
            return null;
        }
        
        electronics.setBrand(parts[4]);
        electronics.setWarrantyPeriod(Integer.parseInt(parts[5]));
        
        Product.fromCSV(csv);
        
        return electronics;
    }
    
}
