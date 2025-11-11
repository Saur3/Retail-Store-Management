package com.saurabh.in;

public class Customer {
	
	    String name;
	    String membership;

	    public Customer(String name, String membership) {
	        
	        this.name = name;
	        this.membership = membership;
	    }

	    double membershipDiscount() {
	        if (membership.equalsIgnoreCase("Gold")) {
	            return 0.10;
	        } else if (membership.equalsIgnoreCase("Silver")) {
	            return 0.05;
	        } else if (membership.equalsIgnoreCase("Regular")) {
	            return 0;
	        } else {
	            System.out.println("Invalid membership type");
	            return 0;
	        }
	    }
	}



