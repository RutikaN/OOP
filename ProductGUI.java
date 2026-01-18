/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shoppingsystemcw;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author rruti
 */
public class ProductGUI {
    
    private static final  String[][] PRODUCTS = {
            {"1", "Electronics", "Smartphone", "599.99", "Samsung Galaxy S11 256GB","12"},
            {"2", "Clothing", "T-Shirt", "19.99", "Red Velvet Cloth","S"},
            {"3", "Electronics", "Laptop", "600.00", "HP","24"},
            {"4", "Electronics", "TV", "900.99", "SAMSUNG","12"},
            {"5", "Clothing", "Jeans", "55.99", "Blue","M"},
       
            // Add more products here
    };


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("OOO");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        JLabel categoryLabel = new JLabel("Select Product Category");
        categoryLabel.setBounds(10, 20, 200, 30);
        panel.add(categoryLabel);

        String[] categories = {"All", "Electronics", "Clothing"};
        JComboBox<String> categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setBounds(220, 20, 300, 30);
        panel.add(categoryComboBox);

        JTable table = new JTable();
        table.setBounds(10, 70, 750, 450);
        panel.add(table);

        categoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCategory = (String) categoryComboBox.getSelectedItem();
                populateTable(table, selectedCategory);
            }
        });

        populateTable(table, "All");
    }

    private static void populateTable(JTable table, String category) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Product Id");
        model.addColumn("Category");
        model.addColumn("Name");
        model.addColumn("Price");
        model.addColumn("Info");

        if (category.equals("All")) {
            
            for (String[] product : PRODUCTS) {
                model.addRow(product);
            }

        } else if (category.equals("Electronics")) {
            
            for (String[] product : PRODUCTS) {
                model.addRow(product);
            }

        } else if (category.equals("Clothing")) {
            
        }

        table.setModel(model);
    }
}
    

