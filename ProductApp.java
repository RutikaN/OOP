package com.mycompany.shoppingsystemcw.GUI;
//java utilities to create GUI
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.util.*;
import java.util.List;

public class ProductApp extends JFrame {   //Jframe will open a window
    //variables declared
    private static ArrayList<Product> productList;
    private static Map<String, Integer> cart;
    private static Map<Category, Integer> quantityCount;

    public static void productAppGui() {
        SwingUtilities.invokeLater(() -> {
            createGUI();
        });
    }

    public static void createGUI() {  //This creates the table, that includes the frame, panels, buttons, etc.
        JFrame frame = new JFrame("Product App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        
        productList = new ArrayList<>();
        cart = new HashMap<>();
        quantityCount = new HashMap<>();//This insures the product list, shopping cart and counts the qualtity of items added.
        
        //Add products
        AddProductsToProductList();

        JPanel panel = new JPanel(new BorderLayout());

        JPanel panel1 = new JPanel(new BorderLayout());

        // Top panel with filter box
        JPanel topPanel = new JPanel();
        JComboBox<String> category = new JComboBox<>(new String[]{"All", "Electronics", "Clothes"});
        category.setBounds(220, 20, 300, 30);
        category.setSelectedIndex(0);

        JLabel categoryLabel = new JLabel("Select Product Category: ");
        categoryLabel.setBounds(10, 20, 200, 30);

        JButton shoppingCartButton = new JButton("Shopping Cart");
        shoppingCartButton.setBounds(550, 10, 150, 50);
        panel.add(shoppingCartButton);

        panel1.add(categoryLabel, BorderLayout.LINE_START);
        panel1.add(category, BorderLayout.CENTER);
        panel1.add(shoppingCartButton, BorderLayout.LINE_END);


        panel.add(panel1, BorderLayout.NORTH);


        //Table
          JPanel tablePanel = new JPanel();
        JPanel t = new JPanel();
        t.setLayout(new GridLayout(0, 1));

        String[] columns = {"Product ID", "Product Name", "Category", "Price"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        table.setBounds(10, 80, 750, 200);


        
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);
        //Set Comparator for productName column
        sorter.setComparator(1, Comparator.comparing(o -> o.toString().toLowerCase()));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 80, 750, 200);

        t.add(scrollPane, BorderLayout.NORTH);

        //ProductDetailsText
        JPanel detailsPanel = new JPanel(new BorderLayout());
        JLabel productLabel = new JLabel("Product Details: ");
        // productLabel.setBounds(10, 280, 750, 10);
        detailsPanel.add(productLabel, BorderLayout.NORTH);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        Border border = BorderFactory.createLineBorder(Color.BLUE);
        textArea.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        textArea.setBounds(10, 300, 750, 200);

        detailsPanel.add(textArea, BorderLayout.CENTER);

        t.add(detailsPanel);

        panel.add(t, BorderLayout.CENTER);


        JButton addToCart = new JButton("Add To Shopping Cart");
        addToCart.setBounds(new Rectangle(0, 0, 200, 50));
        panel.add(addToCart, BorderLayout.SOUTH);

        // Update the GUI based on the productList
        filterProducts("All", tableModel, table);


        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                displayProductDetails(table, textArea);
            }
        });

        category.addActionListener(e -> filterProducts(category.getSelectedItem().toString(), tableModel, table));
        addToCart.addActionListener(e -> addToCart(table));
        shoppingCartButton.addActionListener(e -> shoppingCart());


        frame.add(panel);
        frame.setVisible(true);

    }

    //Filter the products
    private static void filterProducts(String category, DefaultTableModel tableModel, JTable table) {
        tableModel.setRowCount(0); // Clear the table
        for (Product product : productList) {
            if (category.equals("All") || (category.equals("Electronics") && product instanceof ElectronicProduct) ||
                    (category.equals("Clothes") && product instanceof ClothingProduct)) {
                tableModel.addRow(new Object[]{product.getProductId(), product.getProductName(), product.getCategory(), product.getPrice()});
            }
        }

        
        if (category.equals("All")) {
            table.getRowSorter().toggleSortOrder(1); // Toggle sorting for productName column
            table.getRowSorter().toggleSortOrder(1); // Revert to alphabetical order
        }

        changeColorWhenAvailabilityIsLow(table);
    }


    //Display product details unders
    private static void displayProductDetails(JTable table, JTextArea textArea) {
        int row = table.getSelectedRow();
        if (row != -1) {
            int selectedModelRowIndex = table.convertRowIndexToModel(row);
            Product selectedProduct = productList.get(selectedModelRowIndex);
            String additionalInfo = "";

            if (selectedProduct instanceof ElectronicProduct) {
                ElectronicProduct electronicProduct = (ElectronicProduct) selectedProduct;
                additionalInfo = "Product Name: " + electronicProduct.getProductName() + "\n";
            } else if (selectedProduct instanceof ClothingProduct) {
                ClothingProduct clothingProduct = (ClothingProduct) selectedProduct;
                additionalInfo = "Color: " + clothingProduct.getColour() + "\n" +
                        "Size: " + clothingProduct.getSize() + "\n";
            }
            changeColorWhenAvailabilityIsLow(table);
            textArea.setText(selectedProduct.toString() + "\n" + additionalInfo);
        }
    }

    private static void addToCart(JTable table) {
        int row = table.getSelectedRow();
        if (row != -1) {
            int selectedModelRowIndex = table.convertRowIndexToModel(row);
            Product selectedProduct = productList.get(selectedModelRowIndex);

            if (selectedProduct.getAvailability() > 0) {
                selectedProduct.setAvailability(selectedProduct.getAvailability() - 1);
                if (selectedProduct.getAvailability() <= 3) {
                    changeColorWhenAvailabilityIsLow(table);
                }
                Integer val = cart.getOrDefault(selectedProduct.getProductId(), 0);
                val++;
                cart.put(selectedProduct.getProductId(), val);
            } else {
                JOptionPane.showMessageDialog(table, "Item is out of stock!");
            }
        }
    }

    private static void shoppingCart() {
        JFrame frame = new JFrame("Shopping Cart");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);

        JPanel panel = new JPanel();
        frame.add(panel);
        shoppingCartComponents(panel);
        frame.setVisible(true);
    }

    private static void shoppingCartComponents(JPanel panel) {

        JPanel shoppingCartPanel = new JPanel(new BorderLayout());
        String[] columns = {"Product", "Quantity", "Price"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            var product = productList.stream().filter(e -> e.getProductId().equals(entry.getKey())).findFirst();
            product.ifPresent(value -> tableModel.insertRow(tableModel.getRowCount(), new Object[]{"<html>" + value.getProductId() + "<br>" + value.getProductName() + "</html>", entry.getValue(), value.getPrice()}));
        }

        //Calculates price for shopping cart page
        List<BigDecimal> prices = calculatePrice();

        JTable table = new JTable(tableModel);
        table.setRowHeight(100);

        JScrollPane scrollPane = new JScrollPane(table);
        shoppingCartPanel.add(scrollPane, BorderLayout.NORTH);

        JPanel priceDisplay = new JPanel(new BorderLayout());
        JLabel totalPrice = new JLabel();
        JLabel discountPrice = new JLabel();
        JLabel finalTotal = new JLabel();
        BigDecimal finalPrice = prices.get(0).subtract(prices.get(1));
        totalPrice.setText("Total           " + prices.get(0).toString());
        discountPrice.setText("Three Items in same Category Discounted (20%)         " + prices.get(1).toString());
        finalTotal.setText("Final Total           " + finalPrice);

        priceDisplay.add(totalPrice, BorderLayout.NORTH);
        priceDisplay.add(discountPrice, BorderLayout.CENTER);
        priceDisplay.add(finalTotal, BorderLayout.SOUTH);

        shoppingCartPanel.add(priceDisplay, BorderLayout.CENTER);

        panel.add(shoppingCartPanel);

    }

    private static List<BigDecimal> calculatePrice() {
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal discount = BigDecimal.ZERO;

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            var product = productList.stream().filter(e -> e.getProductId().equals(entry.getKey())).findFirst();
            if (product.isPresent()) {
                BigDecimal totalPrice = product.get().getPrice().multiply(BigDecimal.valueOf(entry.getValue()));
                total = total.add(totalPrice);

                var val = quantityCount.getOrDefault(product.get().getCategory(), 1);
                val++;
                quantityCount.put(product.get().getCategory(), val);
            }
        }

        boolean discountToApply = quantityCount.entrySet().stream().anyMatch(e -> e.getValue() > 3);
        discount = discountToApply ? discount.add(total.multiply(BigDecimal.valueOf(0.2))) : BigDecimal.ZERO;
        return List.of(total, discount);
    }

    //Change color to table row when availability is low
    private static void changeColorWhenAvailabilityIsLow(JTable table) {
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int modelRow = table.convertRowIndexToModel(row);
                Product product = productList.get(modelRow);

                if (product.getAvailability() <= 3) {
                    cellComponent.setBackground(Color.WHITE);
                    cellComponent.setForeground(Color.RED);
                } else {
                    cellComponent.setBackground(table.getBackground());
                    cellComponent.setForeground(table.getForeground());
                }
                return cellComponent;
            }
        });
    }

    //Add products here
    private static void AddProductsToProductList() {
        // Sample Products
        ElectronicProduct TV = new ElectronicProduct("A1000", "TV", Category.ELECTRONICS, BigDecimal.valueOf(299.99), 5, "Samsung");
        ElectronicProduct Mobile = new ElectronicProduct("M147", "Mobile", Category.ELECTRONICS, BigDecimal.valueOf(329.99), 5, "Google");
        ElectronicProduct Laptop = new ElectronicProduct("L258", "Laptop", Category.ELECTRONICS, BigDecimal.valueOf(399.99), 5, "HP");
        ElectronicProduct dishwasher = new ElectronicProduct("A203", "Dishwasher", Category.ELECTRONICS, BigDecimal.valueOf(500), 2, "Bosh");
        ClothingProduct shirt = new ClothingProduct("B001", "Shirt", Category.CLOTHING, BigDecimal.valueOf(39.99), 10, "S", "White");
        ClothingProduct legging = new ClothingProduct("B201", "Leggings", Category.CLOTHING, BigDecimal.valueOf(29.90), 2, "M", "Black");
        ClothingProduct Jacket = new ClothingProduct("J101", "Jacket", Category.CLOTHING, BigDecimal.valueOf(95.99), 11, "L", "Grey");
        ClothingProduct Gloves = new ClothingProduct("G245", "Gloves", Category.CLOTHING, BigDecimal.valueOf(5.00), 15, "S", "Black");

        productList.add(TV);
        productList.add(Mobile);
        productList.add(Laptop);
        productList.add(dishwasher);
        productList.add(shirt);
        productList.add(legging);
        productList.add(Jacket);
        productList.add(Gloves);
    }


}