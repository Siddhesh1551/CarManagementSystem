package com.tka.Car_Management_System_Project;

public abstract class Vehical {
	private String vehicalBrand;
	private String vehicalColour;
	private int vehicalSpeed;
	private double vehicalPrice;
	
	//constructor
	public Vehical() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Vehical(String vehicalBrand, String vehicalColour, int vehicalSpeed, double vehicalPrice) {
		super();
		this.vehicalBrand = vehicalBrand;
		this.vehicalColour = vehicalColour;
		this.vehicalSpeed = vehicalSpeed;
		this.vehicalPrice = vehicalPrice;
	}
	
	//getter and setter
	public String getVehicalBrand() {
		return vehicalBrand;
	}
	public void setVehicalBrand(String vehicalBrand) {
		this.vehicalBrand = vehicalBrand;
	}
	public String getVehicalColour() {
		return vehicalColour;
	}
	public void setVehicalColour(String vehicalColour) {
		this.vehicalColour = vehicalColour;
	}
	public int getVehicalSpeed() {
		return vehicalSpeed;
	}
	public void setVehicalSpeed(int vehicalSpeed) {
		this.vehicalSpeed = vehicalSpeed;
	}
	public double getVehicalPrice() {
		return vehicalPrice;
	}
	public void setVehicalPrice(double vehicalPrice) {
		this.vehicalPrice = vehicalPrice;
	}
	
	//accept and show abstract method
	public abstract void acceptProperties();
	public abstract void showProperties();
	
	//toString
	@Override
	public String toString() {
		return "Vehical [vehicalBrand=" + vehicalBrand + ", vehicalColour=" + vehicalColour + ", vehicalSpeed="
				+ vehicalSpeed + ", vehicalPrice=" + vehicalPrice + "]";
	}

	
}
