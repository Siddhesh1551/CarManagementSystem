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
	public Car(String vehicalBrand, String vehicalColour, int vehicalSpeed, double vehicalPrice,String carType, String carModel, String driveType,  Fuel fuel) {
		super(vehicalBrand, vehicalColour, vehicalSpeed, vehicalPrice);
		this.carType = carType;
		this.carModel = carModel;
		this.driveType = driveType;
		this.fuel = fuel;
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
		List<Car> sortedList = new ArrayList<>(carList);
		
		//using comparable
		Collections.sort(sortedList);
	    System.out.println("Comparable Sorting:");
	    for (Car c : sortedList) {
	        System.out.println(c);
	    }

	    // Using Comparator
	    Collections.sort(sortedList, new Car());
	    System.out.println("Comparator Sorting:");
	    for (Car c : sortedList) {
	        System.out.println(c);
	    }
	}
	
	//override comparable method
	@Override
	public int compareTo(Car car) {
		if(this.getVehicalPrice()>car.getVehicalPrice()) {
			return 1;
		}
		else if(this.getVehicalPrice()<car.getVehicalPrice()) {
			return -1;
		}
		else {
			return 0;
		}
	}
	
	 //override comparator method
	 @Override
	 public int compare(Car c1, Car c2) {
		 return Double.compare(c2.getVehicalPrice(),c1.getVehicalPrice());
	 }	
	
	//1.print all car information in list
	public void printCarList() {
		Iterator<Car> itr = Car.carList.iterator();
        while (itr.hasNext()) {
            Car c = itr.next();
            System.out.println(c);
        }
	}
	//Using StreamAPI
	public void printCarListUsingStramAPI() {
		carList.stream().forEach(s->System.out.println(s));
	}

	//2.print total price of cars 
	public void totalPriceOfCar() {
		Iterator<Car> itr=Car.carList.iterator();
		double totalPrice=0;
		while(itr.hasNext()) {
			Car c=itr.next();
			totalPrice=totalPrice+c.getVehicalPrice();
		}
		System.out.println("Total Price: " + String.format("%.2f", totalPrice));		
	}
	//Using StreamAPI
	public void totalPriceOfCarUsingStreamAPI() {
		double totalPriceOfCar=carList.stream().mapToDouble(s->s.getVehicalPrice()).sum();
		System.out.println("Total Price Of Car: "+totalPriceOfCar);		
	}
	
	//3.print average price of car
	public void averagePriceOfCar() {
		Iterator<Car> itr=Car.carList.iterator();
		double totalPrice=0;
		double averagePrice=0;
		while(itr.hasNext()) {
			Car c=itr.next();
			totalPrice=totalPrice+c.getVehicalPrice();
		}
		averagePrice=totalPrice/Car.carList.size();
		System.out.println("Average Price: " +String.format("%.2f", averagePrice));
	}
	//Using StreamAPI
	public void averagePriceOfCarUsingStreamAPI() {
		double avgPrice=carList.stream().mapToDouble(s->s.getVehicalPrice()).average().getAsDouble();
		System.out.println("Average Price: "+avgPrice);
	}
	
	//4.print count of cars
	public void countOfCars() {
		Iterator<Car> itr=Car.carList.iterator();
		int carCount=0;
		while(itr.hasNext()) {
			Car c=itr.next();
			carCount++;
		}
		System.out.println("Total Cars: "+carCount);
	}
	//Using StreamAPI
	public void countCarsUsingStramAPI() {
		long countCars=carList.stream().count();
		System.out.println("Total Cars: "+countCars);
	}
	
	//5.print max price of car
	public void maxPriceOfCar() {
		Iterator<Car> itr=Car.carList.iterator();
		double maxPrice=0;
		while(itr.hasNext()) {
			Car c=itr.next();
			if(maxPrice<c.getVehicalPrice()) {
				maxPrice=c.getVehicalPrice();
			}
		}
		System.out.println("Maximum Price: " + String.format("%.2f", maxPrice));
	}
	//Using StreamAPI
	public void maxPriceOfCarUsingStreamAPI() {
		double maxPrice=carList.stream()
				.mapToDouble(c->c.getVehicalPrice())
				.max().getAsDouble();
		System.out.println("Maximum Price: "+maxPrice);
	}
	
	
	//6.print minimum price of car
	public void minPriceOfCar() {
		Iterator<Car> itr=Car.carList.iterator();
		double minPrice = Double.MAX_VALUE;
		while(itr.hasNext()) {
			Car c=itr.next();
			if(minPrice>c.getVehicalPrice()) {
				minPrice=c.getVehicalPrice();
			}
		}
		System.out.println("Minimum Price: " + String.format("%.2f", minPrice));
	}
	//Using StreamAPI
	public void minPriceOfCarUsingStreamAPI() {
		double minPrice=carList.stream()
				.mapToDouble(c->c.getVehicalPrice())
				.min().getAsDouble();
		System.out.println("Minimum Price: "+minPrice);
	}
	
	//7.print car information that have petrol as fuel 
	public void carHasPetrolAsFuel() {
		Iterator<Car> itr=Car.carList.iterator();
		while(itr.hasNext()) {
			Car c=itr.next();
			if(c.getFuel() instanceof Petrol) {
				System.out.println(c);
			}
		}
	}
	//Using StreamAPI
	public void carHasPetrolAsFuelUsingStreamAPI() {
		carList.stream().filter(c -> c.getFuel() instanceof Petrol).forEach(c -> System.out.println(c));
	}
	
	
	//8.print car information that have diesel as fuel 
	public void carHasDieselAsFuel() {
		Iterator<Car> itr=Car.carList.iterator();
		while(itr.hasNext()) {
			Car c=itr.next();
			if(c.getFuel() instanceof Diesel) {
				System.out.println(c);
			}
		}
	}
	//Using StreamAPI
	public void carHasDieselAsFuelUsingStreamAPI() {
		carList.stream().filter(c -> c.getFuel() instanceof Diesel).forEach(c -> System.out.println(c));
	}
	
	//9.print car information that have cng as fuel 
	public void carHasCNGAsFuel() {
		Iterator<Car> itr=Car.carList.iterator();
		while(itr.hasNext()) {
			Car c=itr.next();
			if(c.getFuel() instanceof Cng) {
				System.out.println(c);
			}
		}
	}
	//Using StreamAPI
	public void carHasCNGAsFuelUsingStreamAPI() {
		carList.stream().filter(c -> c.getFuel() instanceof Cng).forEach(c -> System.out.println(c));
	}		
		
	//10.print car information by price from lower to higher 
	public void sortCarPriceFromLowerToHigher() {
		List<Car> sortedList = new ArrayList<>(carList);
		Collections.sort(sortedList);
		Iterator<Car> itr = sortedList.iterator();
	    while (itr.hasNext()) {
	        Car c = itr.next();
	        System.out.println(c);
	    }
	}
	//Using StreamAPI
	public void sortCarPriceFromLowerToHigherUsingStreamAPI() {
		List<Car> sortedList = new ArrayList<>(carList);
		sortedList.stream().sorted((c1, c2) -> Double
			.compare(c1.getVehicalPrice(), c2.getVehicalPrice()))
			.forEach(c -> System.out.println(c));
	}
	
	//11.print car information by price from Higher to lower 
	public void sortCarPriceFromHigherToLower() {
		List<Car> sortedList = new ArrayList<>(carList);
		Collections.sort(sortedList, new Car());
		Iterator<Car> itr = sortedList.iterator();
	    while (itr.hasNext()) {
	        Car c = itr.next();
	        System.out.println(c);
	    }
	}
	//Using StreamAPI
	public void sortCarPriceFromHigherToLowerUsingStreamAPI() {
		List<Car> sortedList = new ArrayList<>(carList);
		sortedList.stream().sorted((c1, c2) -> Double
			.compare(c2.getVehicalPrice(), c1.getVehicalPrice()))
			.forEach(c -> System.out.println(c));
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
