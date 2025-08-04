package com.VehicleManagementApp;
	class Car extends Vehicle {
	    private int seatingCapacity;

	    public Car(String brand, String model, int speed, String fuelType, int seatingCapacity) {
	        super(brand, model, speed, fuelType);
	        this.seatingCapacity = seatingCapacity;
	    }

	    @Override
	    public void displayInfo() {
	        super.displayInfo();
	        System.out.println("Seating Capacity: " + seatingCapacity);
	    }
	}

	// Child Class: Bike
	class Bike extends Vehicle {
	    private boolean hasGear;

	    public Bike(String brand, String model, int speed, String fuelType, boolean hasGear) {
	        super(brand, model, speed, fuelType);
	        this.hasGear = hasGear;
	    }

	    @Override
	    public void displayInfo() {
	        super.displayInfo();
	        System.out.println("Has Gear: " + (hasGear ? "Yes" : "No"));
	    }
	}
	// Child Class: Truck
	class Truck extends Vehicle {
	    private double loadCapacity;

	    public Truck(String brand, String model, int speed, String fuelType, double loadCapacity) {
	        super(brand, model, speed, fuelType);
	        this.loadCapacity = loadCapacity;
	    }

	    @Override
	    public void displayInfo() {
	        super.displayInfo();
	        System.out.println("Load Capacity: " + loadCapacity + " tons");
	    }
	}

