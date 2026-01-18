/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rruti
 */
public class ShoppingCart {
    public List<Product> products;
    
    //Constructor 
    public ShoppingCart(){
        this.products = new ArrayList<>();
    }
    
    //methods for adding, removing,and calcualtiing the total cost
     public void addProductToCart(Product product) {
        products.add(product);
     }
     
     
     public void removeProductFromCart(Product product){
         products.remove(product);
     }
     
     public double calculateTotalCost(){
         double totalCost =0;
         for(Product product : products){
             totalCost += product.getPrice();
         }
         return totalCost;
     }

}
