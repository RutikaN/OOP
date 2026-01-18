/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

import com.mycompany.shoppingsystemcw.GUI.ProductApp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
import java.io.*;

/**
 *
 * @author rruti
 */
public class WestminsterShoppingManager implements ShoppingManager{
    private final List<Product> productList;
    //private final ShoppingCart ShoppingCart;


    public WestminsterShoppingManager(){
        this.productList = new ArrayList<>();
        //this.ShoppingCart = new ShoppingCart();
    }
    
    
    
    @Override
    public void addProduct(Product product){
        productList.add(product);
        System.out.println("Product added successfully: " + product.getProductName() + " (Product ID: " + product.getProductId() + ")");
    }
    
    @Override
    public void deleteProduct(String productId){
        Product deletedProduct = null;
        
        for(Product product : productList){
            if(product.getProductId().equals(productId)){
                deletedProduct = product;
                productList.remove(product);
                System.out.println("Product deleted: "+product.getProductName()
                        +" (ID: "+product.getProductId()+ ")");
                System.out.println("Total number of items available: "+product.getAvailableItems());
                break;
            }
        }
        if (deletedProduct == null){
            System.out.println("Product with ID number "+ productId + " not found. ");
        }
    }
    
    @Override
    public void displayProducts(){
        Collections.sort(productList, (p1, p2) -> p1.getProductId().compareTo(p2.getProductId()));//This will sort the product list in alphabetic order.
        
        for (Product product: productList){
            product.displayInfo();
            if (product instanceof Electronics){
                System.out.println("Product category: Electronics");
            } else if (product instanceof Clothing){
                System.out.println("Product category: Clothing");
            }
            System.out.println();
        }
    }
    
    
    @Override
    public void displayMenu(){
        Scanner scanner = new Scanner(System.in);
        
        while(true){
            System.out.println("Welcome to the Online shopping System!");
            System.out.println("Enter 1 to add a new product.");
            System.out.println("Enter 2 to delete a product.");
            System.out.println("Enter 3 to display the product list.");
            System.out.println("Enter 4 to exit the system.");
            System.out.println("Enter 5 to open the GUI.");
            System.out.print("Please Enter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice){
                case 1:
                    addNewProduct();
                    break;
                case 2:
                    deleteProductById();
                    break;
                case 3:
                    displayProducts();
                    break;
                case 4:
                    System.out.println("Thank you for using online shopping system. GoodBye.");
                    scanner.close();
                    System.exit(0);
                case 5:
                    //open graphical interface
                    ProductApp.productAppGui();
                    break;
                default:
                    System.out.println("You have entered an invalid option. Please enter a avalid option.");
                   
            }
            
        }
            
    }
    
    private void addNewProduct(){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("****Add a new product*****");
        System.out.println("1. Add Electronics");
        System.out.println("2. Add Clothing");
        System.out.println("Enter your your choice: ");
        
        int choice = scanner.nextInt();
        //scanner.nextInt();
        
        System.out.print("Enter product ID: ");
        String productId = scanner.next();
        System.out.print("Enter name of the product: ");
        String productName = scanner.next();
        System.out.print("Enter number of avaible items: ");
        int availableItems = scanner.nextInt();
        System.out.print("Enter product price(£): ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        
        switch (choice) {
            case 1 -> {
                System.out.print("Enter product's brand: ");
                String brand = scanner.nextLine();
                System.out.print("Eneter Warranty period of the product(Months): ");
                int warrantyPeriod = scanner.nextInt();
                Electronics electronics = new Electronics(productId, productName, availableItems, price, brand, warrantyPeriod);
                addProduct(electronics);
            }
            case 2 -> {
                System.out.println("Enter size of the product(S, M, L,ect.): ");
                String size = scanner.nextLine();
                System.out.print("Eneter the colour of the product: ");
                String color = scanner.nextLine();
                Clothing clothing = new Clothing(productId, productName, availableItems, price, size, color);
                addProduct(clothing);
            }
            default -> System.out.println("You have entered invalid choice. Product is not added.");
        }
    }
    
    private void deleteProductById(){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the product ID of the product you want to delete: ");
        String productId = scanner.nextLine();
        
        
        deleteProduct(productId);
        
    }
    
    
    @Override
    public void saveToFile(String fileName) throws IOException {
    try(PrintWriter writer = new PrintWriter(new FileWriter(fileName))){
        for (Product product : productList){
            writer.println(product.toCSV());
        }
        System.out.println("Products has been saved to file: "+fileName);
        }
    }



    @Override
    public void loadFromFile(String fileName) throws IOException {
    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
        String line;
        while ((line = reader.readLine())!=null){
        Product product = Product.fromCSV(line);
        if (product != null){
            productList.add(product);
        }
        System.out.println("Products has been loaded from file: "+ fileName);
        }
    }
    
    
}
}
    
        
        
        
  
 


        
        
    

    
    

    
    