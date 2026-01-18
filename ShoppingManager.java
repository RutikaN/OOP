/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

import java.io.IOException;
/**
 *
 * @author rruti
 */
public interface ShoppingManager {
    void addProduct(Product product);
    void deleteProduct(String productId);
    void displayMenu();
    void displayProducts();
    void saveToFile(String fileName) throws IOException;
    void loadFromFile(String fielName) throws IOException;
            
}
