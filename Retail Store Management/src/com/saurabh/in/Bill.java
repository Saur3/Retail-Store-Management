package com.saurabh.in;

public class Bill {
	
	    double subtotal = 0;
	    double totalTax = 0;

	    void addToCart(Product p, int quantity) {
	        if (quantity <= p.quantity) {
	            double cost = p.price * quantity;
	            double tax = cost * p.getTaxRate();

	            subtotal += cost;
	            totalTax += tax;
	            p.quantity -= quantity;

	            System.out.println("Product name : " + p.name + "    Quantity : " + quantity);
	        } else {
	            System.out.println(p.name + " is currently out of stock");
	        }
	    }

	    void finalPayment(Customer cust) {
	        double discount = subtotal * cust.membershipDiscount();
	        double finalBill = subtotal - discount + totalTax;

	        System.out.println("Customer name : " + cust.name);
	        System.out.println("Customer Membership type :- " + cust.membership);
	        System.out.println("Total : " + subtotal);
	        System.out.println("Discounted Amount : " + discount);
	        System.out.println("Total Tax amount applied : " + totalTax);
	        System.out.println("Final amount to pay : " + finalBill);
	    }
	}



