package com.pizzabillgenerator;
	class DeluxePizza extends Pizza {
	    public DeluxePizza(String size) {
	        super(size);  // Call the parent constructor
	        super.addExtraCheese();   // Automatically add cheese
	        super.addExtraToppings(); // Automatically add toppings
	    }
	}



