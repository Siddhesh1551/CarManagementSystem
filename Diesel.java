package com.tka.Car_Management_System_Project;

import java.util.Scanner;

public class Diesel implements Fuel{
	private String fuelType;
	
	//constructor
	public Diesel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Diesel(String fuelType) {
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
		System.out.println("Diesel");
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
		return "Diesel [fuelType=" + fuelType + "]";
	}
	
	
	
}
