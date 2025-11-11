package com.saurabh.in;

public class TestProduct {
	
	
	    public static void main(String[] args) {
	        Product Laptop = new Product(1, "Laptop", "Electronics", 50000, 50);
	        Product Rice = new Product(2, "Rice", "Groceries", 500, 200);
	        Product Jeans = new Product(3, "Jeans", "Clothing", 1200, 100);

	        
	        Customer c = new Customer("Saurabh", "GOLD");

	        Bill bill = new Bill();

	        bill.addToCart(Laptop, 2);
	        bill.addToCart(Jeans, 5);
	        bill.addToCart(Rice, 12);
	        
	        bill.finalPayment(c);
	        
	        System.out.println("+====================================+");
	        
	        Customer c1 = new Customer("Sidd", "SILVER");

	        Bill bill1 = new Bill();

	        bill1.addToCart(Laptop, 4);
	        bill1.addToCart(Jeans, 3);
	        bill1.addToCart(Rice, 15);
	        
	        bill1.finalPayment(c1);
	    }
	}



