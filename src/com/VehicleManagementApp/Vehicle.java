package com.VehicleManagementApp;

public class Vehicle {
	private String brand;
	private String model;
	private  int speed;
	private String fuelType;
	
	public Vehicle(String brand, String model, int speed, String fuelType) {
		super();
		this.brand = brand;
		this.model = model;
		this.speed = speed;
		this.fuelType = fuelType;
	}
	// Methods
	public void start() {
		System.out.println(brand+"---"+model+"Is Starting");
	}
	public void stop() {
		System.out.println(brand + "---" + model + " is stopping");
	}
	public void displayInfo() {
        System.out.println("\n🚗 Vehicle Info 🚗");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}
	


