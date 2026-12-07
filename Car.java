package com.tka.Car_Management_System_Project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Car extends Vehical implements Comparable<Car>,Comparator<Car>{
	private String carType;
	private String carModel;
	private String driveType;
	private Fuel fuel;
	public static List<Car> carList = new ArrayList<>();
	
	//constructor
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Car(String vehicalBrand, String vehicalColour, int vehicalSpeed, double vehicalPrice) {
		super(vehicalBrand, vehicalColour, vehicalSpeed, vehicalPrice);
		// TODO Auto-generated constructor stub
	}
	public Car(String carType, String carModel, String driveType) {
		super();
		this.carType = carType;
		this.carModel = carModel;
		this.driveType = driveType;
	}
	public Car(String vehicalBrand, String vehicalColour, int vehicalSpeed, double vehicalPrice,String carType, String carModel, String driveType) {
		super(vehicalBrand, vehicalColour, vehicalSpeed, vehicalPrice);
		this.carType = carType;
		this.carModel = carModel;
		this.driveType = driveType;
		carList.add(this);
	}
	
	//getter and setter
	public Fuel getFuel() {
	    return fuel;
	}
	public void setFuel(Fuel fuel) {
	    this.fuel = fuel;
	}
	public String getCarType() {
		return carType;
	}
	public void setCarType(String carType) {
		this.carType = carType;
	}
	public String getCarModel() {
		return carModel;
	}
	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}
	public String getDriveType() {
		return driveType;
	}
	public void setDriveType(String driveType) {
		this.driveType = driveType;
	}
	
	//sort car by price
	public static void sortCarPrice() {
//		Collections.sort(carList);
		Collections.sort(carList, new Car());
	}
	
	//override comparable method
	@Override
	public int compareTo(Car car) {
		if(this.getVehicalPrice()>car.getVehicalPrice()) {
			return -1;
		}
		else if(this.getVehicalPrice()<car.getVehicalPrice()) {
			return 1;
		}
		else {
			return 0;
		}
	}
	
	 //override comparator method
	 @Override
	 public int compare(Car c1, Car c2) {
		 return Double.compare(c1.getVehicalPrice(),c2.getVehicalPrice());
	 }	
	
	//print car List
	public static void printCarList() {
		Iterator<Car> itr = Car.carList.iterator();
        while (itr.hasNext()) {
            Car c = itr.next();
            System.out.println(c);
        }
	}
	
	//update car into array
	public static void updateCarInArray() {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter Car Brand to Update:");
	    String brand = sc.next();
	    System.out.println("Enter Car Model to Update:");
	    String model = sc.next();

	    Iterator itr=carList.iterator();
	    while (itr.hasNext()) {
	        Car c =(Car)itr.next();
	        if (c.getVehicalBrand().equalsIgnoreCase(brand)
	            && c.getCarModel().equalsIgnoreCase(model)) {
	            System.out.println("Car Found!");
	            System.out.println("----- Existing Car Details -----");
	            c.showProperties();
	            System.out.print("Fuel: ");
	            c.getFuel().fuelName();
	            
	            System.out.println("\nSelect Property to Update:");
	            System.out.println("1. Vehicle Brand");
	            System.out.println("2. Vehicle Colour");
	            System.out.println("3. Vehicle Speed");
	            System.out.println("4. Vehicle Price");
	            System.out.println("5. Car Type");
	            System.out.println("6. Car Model");
	            System.out.println("7. Drive Type");
	            System.out.println("8. Fuel");
	            System.out.println("Enter Choice:");
	            int choice = sc.nextInt();
	            switch (choice) {
	                case 1:
	                    System.out.println("Enter New Brand:");
	                    c.setVehicalBrand(sc.next());
	                    break;
	                case 2:
	                    System.out.println("Enter New Colour:");
	                    c.setVehicalColour(sc.next());
	                    break;
	                case 3:
	                    System.out.println("Enter New Speed:");
	                    c.setVehicalSpeed(sc.nextInt());
	                    break;
	                case 4:
	                    System.out.println("Enter New Price:");
	                    c.setVehicalPrice(sc.nextDouble());
	                    break;
	                case 5:
	                    System.out.println("Enter New Car Type:");
	                    c.setCarType(sc.next());
	                    break;
	                case 6:
	                    System.out.println("Enter New Model:");
	                    c.setCarModel(sc.next());
	                    break;
	                case 7:
	                    System.out.println("Enter New Drive Type:");
	                    c.setDriveType(sc.next());
	                    break;
	                case 8:
	                    System.out.println("Select New Fuel:");
	                    System.out.println("1. Petrol");
	                    System.out.println("2. Diesel");
	                    System.out.println("3. CNG");
	                    int fuelChoice = sc.nextInt();
	                    switch (fuelChoice) {
	                        case 1:
	                            c.setFuel(new Petrol("Petrol"));
	                            break;
	                        case 2:
	                            c.setFuel(new Diesel("Diesel"));
	                            break;
	                        case 3:
	                            c.setFuel(new Cng("CNG"));
	                            break;
	                        default:
	                            System.out.println("Invalid Fuel Choice");
	                            return;
	                    }
	                    break;
	                default:
	                    System.out.println("Invalid Update Choice");
	                    return;
	            }
	            System.out.println("Car Updated Successfully!");
	            System.out.println("----- Updated Car Details -----");
	            c.showProperties();
	            System.out.print("Fuel: ");
	            c.getFuel().fuelName();
	            return;
	        }
	    }
	    System.out.println("Car Not Found");
	}
	
	//delete car in array 
	public static void deleteCarFromArray() {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter Car Brand:");
	    String brand=sc.next();
	    System.out.println("Enter Car Model: ");
	    String model=sc.next();
	    Iterator itr = carList.iterator();
	    while (itr.hasNext()) {
	        Car c =(Car)itr.next();
	        if (c.getVehicalBrand().equalsIgnoreCase(brand)
	        		&& c.getCarModel().equalsIgnoreCase(model)) {
	            itr.remove();
	            System.out.println("Car Deleted Successfully");
	            return;
	        }
	    }
	    System.out.println("Car Not Found");
	}
	
	//Search car into Array
	public static void searchCarIntoArray() {
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter Brand to Search:");
	    String brand = sc.next();
	    System.out.println("----------------------");
	    Iterator itr = carList.iterator();
	    while (itr.hasNext()) {
	        Car c =(Car)itr.next();
	        if (c.getVehicalBrand().equalsIgnoreCase(brand)) {
	            System.out.println("Car Found");
	            c.showProperties();
	            c.getFuel().fuelName();
	            System.out.println("----------------------");
	            return;
	        }
	    }
	    System.out.println("Car Not Found");
	}
	
	//add car into array
	public static void addCarIntoArray() {
	    Car c = new Car();
	    c.acceptProperties();
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Select Fuel:");
	    System.out.println("1. Petrol");
	    System.out.println("2. Diesel");
	    System.out.println("3. CNG");
	    int choice = sc.nextInt();
	    switch (choice) {
	        case 1:
	            c.setFuel(new Petrol("Petrol"));
	            break;
	        case 2:
	            c.setFuel(new Diesel("Diesel"));
	            break;
	        case 3:
	            c.setFuel(new Cng("CNG"));
	            break;
	        default:
	            System.out.println("Invalid Fuel Choice");
	            return;
	    }
	    carList.add(c);
	    System.out.println("Car Added Successfully");
	}
	
	//show all cars from array using Iterator
	public static void showAllCarsFromArray() {
		System.out.println("----------------------");
		Iterator itr=carList.iterator();
		while(itr.hasNext()) {
			Car c=(Car)itr.next();
			c.showProperties();
			System.out.print("Fuel Name: ");
	        c.getFuel().fuelName();
	        System.out.println("----------------------");
		}
	}
	
	//accept and show Method
	@Override
	public void acceptProperties(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Vehical Brand: ");
		setVehicalBrand(sc.next());
		System.out.println("Enter Vehical Colour: ");
		setVehicalColour(sc.next());
		System.out.println("Enter Vehical Speed: ");
		setVehicalSpeed(sc.nextInt());
		System.out.println("Enter Vehical Price: ");
		setVehicalPrice(sc.nextDouble());
		System.out.println("Enter Car Type: ");
		setCarType(sc.next());
		System.out.println("Enter Car Model: ");
		setCarModel(sc.next());
		System.out.println("Enter Drive Type: ");
		setDriveType(sc.next());
	}
	@Override
	public void showProperties(){
		System.out.println("Vehical Brand: "+getVehicalBrand());
		System.out.println("Vehical Colour: "+getVehicalColour());
		System.out.println("Vehical Speed: "+getVehicalSpeed()+" km/hr");
		System.out.println("Vehical Price: "+getVehicalPrice()+"/-");
		System.out.println("Car Type: "+getCarType());
		System.out.println("Car Model: "+getCarModel());
		System.out.println("Drive Type: "+getDriveType());
	}
	
	//toString 
	@Override
	public String toString() {
		return super.toString()+" Car [carType=" + carType + ", carModel=" + carModel + ", driveType=" + driveType + ", fuel=" + fuel
				+ "]";
	}
	
}
