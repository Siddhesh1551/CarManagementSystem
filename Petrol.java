package com.tka.Car_Management_System_Project;

import java.util.Scanner;

public class Petrol implements Fuel {
	private String fuelType;
	
	//constructor
	public Petrol() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Petrol(String fuelType) {
		super();
		this.fuelType = fuelType;
	}

	//getter and setter
	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	//Override method 
	@Override
	public void fuelName() {
		System.out.println("Petrol");
	}

	//accept and show properties
	public void acceptProperties() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Fuel Type: ");
		setFuelType(sc.next());
	}
	public void showProperties() {
		System.out.println("Fuel Type: "+getFuelType());
	}
	
	//toString method
	@Override
	public String toString() {
		return "Petrol [fuelType=" + fuelType + "]";
	}

}
