package com.VehicleManagementApp;

public class VehicleApp {// Main Class to Test the App
	    public static void main(String[] args) {
	        // Creating objects of different vehicles
	        Car car = new Car("Toyota", "Camry", 180, "Petrol", 5);
	        Bike bike = new Bike("Honda", "CBR 150R", 120, "Petrol", true);
	        Truck truck = new Truck("Volvo", "FH16", 100, "Diesel", 18.5);

	        // Displaying vehicle details
	        car.displayInfo();
	        car.start();
	        car.stop();

	        bike.displayInfo();
	        bike.start();
	        bike.stop();

	        truck.displayInfo();
	        truck.start();
	        truck.stop();
	    }
	}