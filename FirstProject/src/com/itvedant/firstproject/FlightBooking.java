package com.itvedant.firstproject;
import java.util.Scanner;

public class FlightBooking {
	public static void main(String[] args) {
			
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the passanger name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Age: ");
		int age = sc.nextInt();
		
		System.out.println("Enter number of tickets: ");
		int tickets = sc.nextInt();
		
		System.out.println("Enter price per ticket: ");
		double price = sc.nextDouble();
		
		System.out.println("Do you Want food ? (true/false): ");
		boolean food = sc.nextBoolean() ;
	
		double totalFare = tickets * price;
		
		totalFare += 200;
		
		double discount = (age < 12 || age > 60) ? totalFare * 0.10 : 0;
		
		totalFare -= discount;
		
		boolean offerEligible = (tickets >= 5 && age >=18) ;
		
		double foodCost = food ? tickets * 150 : 0;
		
		totalFare += foodCost;
		
		if(tickets % 2 == 0) {
			System.out.println("Special Offer: Even Number Of Tickets Are Booked !");
		}
		
		System.out.println("\n------ Booking Details ------");
		System.out.println("Passanger Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Tickets: "+tickets);
		System.out.println("Price per Ticket: "+price);
		System.out.println("Food Included: "+food);
		System.out.println("Discount Applied: "+discount);
		System.out.println("Offer Eigible: "+offerEligible);
		System.out.println("Total amount to pay: "+totalFare);
		sc.close();
		
	}
}
