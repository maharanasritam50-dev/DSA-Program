package com.nit.constructor;

public class CarCompany {
     String carBrand;
     int yearOfMake;
     String expectedPrice;
	 CarCompany(){
		this.carBrand = "TATA MOTORS";
		this.yearOfMake = 2025;
		this.expectedPrice = "Not defined";
	 }
	 
	public void displayCarDetails() {
		System.out.println("Car Brand name is: "+carBrand);
		System.out.println("Car was make in the year of : "+yearOfMake);
		System.out.println("Exepect price of the car: "+expectedPrice);
	}
	 
	public static void main(String[] args) {
		
     CarCompany car = new CarCompany();
     car.displayCarDetails();
	}
   
}

