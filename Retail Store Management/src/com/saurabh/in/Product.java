package com.saurabh.in;

public class Product {
	
	
	    int id;
	    String name;
	    String category;
	    double price;
	    int quantity;

	    public Product(int id, String name, String category, double price, int quantity) {
	        
	        this.id = id;
	        this.name = name;
	        this.category = category;
	        this.price = price;
	        this.quantity = quantity;
	    }

	    double getTaxRate() {
	        if (category.equalsIgnoreCase("Electronics")) {
	            return 0.18;
	        } else if (category.equalsIgnoreCase("Clothing")) {
	            return 0.12;
	        } else if (category.equalsIgnoreCase("grocery") || category.equalsIgnoreCase("Groceries")) {
	            return 0.05;
	        } else {
	            return 0.10;
	        }
	    }
	}



