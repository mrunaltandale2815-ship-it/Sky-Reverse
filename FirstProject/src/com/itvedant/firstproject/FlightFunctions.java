package com.itvedant.firstproject;
import java.util.Scanner;

public class FlightFunctions {
	static String source;
	static String destination;
	static String airlineName;
	static byte noOfPassengers;
	static double ticketPrice = 3499.50;
	static double bookingPrice , finalTicketPrice;
	static boolean bookingStatus = false;
	static String passengerCategory;
	static double discount = 0.0;
	
	static void setBookingDetails() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please Enter Details: ");
		System.out.println("Airline Name: ");
		airlineName = sc.next();
		System.out.println("Source: ");
		source = sc.next();
		System.out.println("Destination");
		destination = sc.next();
		
		System.out.println("The ticket Price is Rs: "+ticketPrice);
		System.out.println("Please Enter Number of Passengers: ");
		noOfPassengers = sc.nextByte();
		
		System.out.println("Please Enter the passenger category as 'regular' or 'student' or 'armed forces'? ");
		sc.nextLine();
		passengerCategory = sc.nextLine();
		
		if(noOfPassengers > 0 && noOfPassengers <=5) {
			bookingPrice = noOfPassengers * ticketPrice;
			switch(passengerCategory) {
			case "regular": discount = 5.0;
							break;
			case "student": discount = 10.0;
							break;
			case "armed forces": discount = 20.0;
								break;
			default: System.err.println("Please provide valid Category");
			}
			bookingStatus = true;
			System.out.println("Thank you for Providing Details.");		
		}else {
			System.err.println("Your Booking cannot be processed, as a number of passengers must be 1 to 5.");
			bookingPrice = 0;
		}
		bookingPrice = noOfPassengers * ticketPrice;
		bookingStatus = true;
		System.out.println("Thank You For Providing Details !");
		sc.close();
		
	}
	
	static double calculateFinalTicketFare(double percent) {
		//discount = percent;
		double amountToPay = bookingPrice - bookingPrice * discount / 100;
		return amountToPay;
	}
	
	static void displayBookingDetails() {
		System.out.println("------------------");
		System.out.println("The Flight Booking Details are as Follow:");
		System.out.println("AirLine Name: "+airlineName);
		System.out.println("Source: "+source);
		System.out.println("Destionation: "+destination);
		System.out.println("Number of Passengers: "+noOfPassengers);
		System.out.println("After "+discount+" % discount , the total amount is Rs."+finalTicketPrice);
	}
	public static void main(String[] args) {
		setBookingDetails();
		finalTicketPrice = calculateFinalTicketFare(5.0);
		if(bookingStatus) {
			System.out.println("You need to Pay rupees Rs."+finalTicketPrice);
			bookingStatus = true;
			System.out.println("Your Booking is Confirmed");
			displayBookingDetails();
		}
	}
	
}
