package com.lanka.smartmart.utils;

import com.lanka.smartmart.R;
import com.lanka.smartmart.models.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDataManager {

    public static List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        // House Hold Products
        products.add(new Product(1, "Dish washing Liquid", "500 ml bottle, removes grease effectively",
                280.00, "500ml", "House Hold", R.drawable.dishwashing, 50));
        products.add(new Product(2, "Washing Powder", "1kg pack, suitable for all fabrics",
                450.00, "1kg", "House Hold", R.drawable.detergent, 30));
        products.add(new Product(3, "Toilet Cleaner", "Kills 99.9% germs",
                320.00, "750ml", "House Hold", R.drawable.harpic1, 40));

        // Groceries
        products.add(new Product(4, "Basmati Rice", "Premium quality, 5kg",
                1800.00, "5kg", "Groceries", R.drawable.basmati, 25));
        products.add(new Product(5, "Red Onion", "Fresh farm produce",
                150.00, "1kg", "Groceries", R.drawable.onion, 100));
        products.add(new Product(6, "Sugar", "White Sugar",
                380.00, "1kg", "Groceries", R.drawable.sugar, 60));

        // Personal Care
        products.add(new Product(7, "Shampoo", "Anti-dandruff formula",
                650.00, "200ml", "Personal Care", R.drawable.shampoo, 45));
        products.add(new Product(8, "Body Spray", "Pink Petals",
                550.00, "250ml", "Personal Care", R.drawable.bodyspray, 35));
        products.add(new Product(9, "Soap", "For all skin types",
                480.00, "100ml", "Personal Care", R.drawable.soap, 50));

        // Stationeries
        products.add(new Product(10, "Notebook", "200 pages ruled",
                120.00, "piece", "Stationeries", R.drawable.books, 80));
        products.add(new Product(11, "Pen Set", "Pack of colour pens",
                180.00, "pack", "Stationeries", R.drawable.pen, 90));
        products.add(new Product(12, "Pencil", "Large capacity",
                250.00, "piece", "Stationeries", R.drawable.pencils, 40));

        return products;
    }

    public static List<Product> getProductsByCategory(String category) {
        List<Product> allProducts = getAllProducts();
        List<Product> filteredProducts = new ArrayList<>();

        for (Product product : allProducts) {
            if (product.getCategory().equals(category)) {
                filteredProducts.add(product);
            }
        }

        return filteredProducts;
    }

    public static Product getProductById(int id) {
        List<Product> products = getAllProducts();
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}