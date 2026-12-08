package com.tka.Car_Management_System_Project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class ApplicationStart {
	public static void main(String[] args) {
		Car car=new Car();
		Car c1 = new Car("Maruti", "White", 120, 500000, "SUV", "Swift", "Manual", new Petrol());
		Car c2 = new Car("Hyundai", "Black", 180, 6000000, "SUV", "Creta", "Automatic", new Diesel());
		Car c3 = new Car("BMW", "Blue", 220, 5500000, "Luxury", "BMW X5", "Automatic", new Petrol());
		Car c4 = new Car("Tata", "Red", 140, 200000, "SUV", "Nexon", "Manual", new Cng());
		
//		car.sortCarPrice();
//		Collections.sort(car.carList);
//		car.printCarList();


//		System.out.println("Using Iterator and without using StramAPI:-");
//		car.printCarList();
//		System.out.println();
//		car.totalPriceOfCar();
//		car.averagePriceOfCar();
//		car.countOfCars();
//		car.maxPriceOfCar();
//		car.minPriceOfCar();
//		System.out.println();
//		car.carHasPetrolAsFuel();
//		System.out.println();
//		car.carHasDieselAsFuel();
//		System.out.println();
//		car.carHasCNGAsFuel();
//		System.out.println();
//		car.sortCarPriceFromLowerToHigher();
//		System.out.println();
//		car.sortCarPriceFromHigherToLower();
//		System.out.println();
//		
//		System.out.println("Codes Using StreamAPI:-");
//		car.printCarListUsingStramAPI();
//		System.out.println();
//		car.totalPriceOfCarUsingStreamAPI();
//		car.averagePriceOfCarUsingStreamAPI();
//		car.countCarsUsingStramAPI();
//		car.maxPriceOfCarUsingStreamAPI();
//		car.minPriceOfCarUsingStreamAPI();
//		System.out.println();
//		car.carHasPetrolAsFuelUsingStreamAPI();
//		System.out.println();
//		car.carHasDieselAsFuelUsingStreamAPI();
//		System.out.println();
//		car.carHasCNGAsFuelUsingStreamAPI();
//		System.out.println();
//		System.out.println();
//		car.sortCarPriceFromLowerToHigherUsingStreamAPI();
//		System.out.println();
//		car.sortCarPriceFromHigherToLowerUsingStreamAPI();
        
        
		
//		Scanner sc = new Scanner(System.in);
//        while (true) {
//            System.out.println("\n----- CAR MANAGEMENT SYSTEM -----");
//            System.out.println("1. Add Car");
//            System.out.println("2. Search Car");
//            System.out.println("3. Delete Car");
//            System.out.println("4. Update Car");
//            System.out.println("5. Show All Cars");
//            System.out.println("6. Exit");
//
//            System.out.println("Enter Choice:");
//            int choice = sc.nextInt();
//            switch (choice) {
//                case 1:
//                    Car.addCarIntoArray();
//                    break;
//                case 2:
//                		Car.searchCarIntoArray();
//                    break;
//                case 3:
//                		Car.deleteCarFromArray();
//                    break;
//                case 4:
//                		Car.updateCarInArray();
//                    break;
//                case 5:
//                    Car.showAllCarsFromArray();
//                    break;
//                case 6:
//                    System.out.println("Application Closed");
//                    Car.showAllCarsFromArray();
//                    return;
//                default:
//                    System.out.println("Invalid Choice");
//            }
//        }
	}
}
