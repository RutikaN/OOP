/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shoppingsystemcw;

import java.io.IOException;


/**
 *
 * @author rruti
 */
public class ShoppingSystemCW {

    public static void main(String[] args) {
        WestminsterShoppingManager ShoppingManager = new WestminsterShoppingManager();
        ShoppingManager.displayMenu();
        
        
        
        try {
            ShoppingManager.loadFromFile("products.csv");
        } catch (IOException e) {
            System.out.println("Error loading products from file: " + e.getMessage());
        }

        ShoppingManager.displayMenu();

        try {
            ShoppingManager.saveToFile("products.csv");
        } catch (IOException e) {
            System.out.println("Error saving products to file: " + e.getMessage());
        }
        }

    private static void createAndShowGUI() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
        
        
        
        
    }

