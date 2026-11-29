package com.itvedant.firstproject;
import java.util.Scanner;

public class FlightFunctions {
	static String source;
	static String destination;
	static String airlineName;
	static byte noOfPassengers;
	static double ticketPrice = 3499.50;
	static double bookingPrice, finalTicketPrice;
	static boolean bookingStatus = false;
	static String passengerCategory;
	static double discount = 0.0;
	
	static void setBookingDetails() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please Enter the details: ");
		System.out.print("\nAirline Name: ");
		airlineName = sc.next();
		System.out.print("\nFrom: ");
		source = sc.next();
		System.out.print("\nTo: ");
		destination = sc.next();
		System.out.println("\nTicket Price per Person: "+ticketPrice);
		System.out.print("\nPlease Enter no of Passengers: ");
		noOfPassengers = sc.nextByte();
		System.out.print("\nEnter the passenger category as 'regular', 'student', 'armed forces':");
		sc.nextLine();
		passengerCategory = sc.nextLine();
		bookingPrice = noOfPassengers * ticketPrice;
		bookingStatus = true;
		System.out.println("\nThank You For Providing Details.");
		sc.close();
		
	}
	
	static double calculateFinalTicketFare(double percent) {
		discount = percent;
		double amountToPay = bookingPrice - bookingPrice * discount/100;
		return amountToPay;
	} 
	
	static void displayBookingDetails() {
		System.out.println("---------------");
		System.out.println("Booking Details: ");
		System.out.println("Airline Name: "+airlineName);
		System.out.println("From: "+source);
		System.out.println("To: "+destination);
		System.out.println("No of passengers: "+noOfPassengers);
		System.out.println("After "+discount+" % discount the total booking amount is Rs."+finalTicketPrice);
	}
	
	public static void main(String[] args) {
		setBookingDetails();
		finalTicketPrice = calculateFinalTicketFare(5.0);
		System.out.println("You Need To Pay rupees Rs."+finalTicketPrice);
		bookingStatus = true;
		System.out.println("Your Booking is Confirmed !");
		displayBookingDetails();
		
	}
}
