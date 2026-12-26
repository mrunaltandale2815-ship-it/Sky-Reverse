package com.itvedant.flightmodeloop.models;

import java.util.Scanner;

public class Flight {
	String airline,source,destination,duration;
	double ticketPrice;
	Scanner sc = new Scanner(System.in);
	
	public void displayDetails(){
		System.out.println("***** Flight Deatils *****");
		System.out.print("\nAirline Name: "+airline);
		System.out.print("\nFrom: "+source);
		System.out.print("\nTo: "+destination);
		System.out.print("\nDuration: "+duration);
		System.out.print("\nTicket Price: "+ticketPrice);
	}
	public void setDetails() {
		System.out.println("***** Flight Deatils *****");
		System.out.print("\nAirline Name: ");
		this.airline = sc.next();
		System.out.print("\nFrom: ");
		this.source = sc.next();
		System.out.print("\nTo: ");
		this.destination  = sc.next();
		System.out.print("\nDuration: ");
		this.duration = sc.next();
		System.out.print("\nTicket Price: ");
		this.ticketPrice = sc.nextDouble();
	}
	public Flight() {
		System.out.println("Flight object created using zero constructor");
	}
	
	public Flight(String airline, String source, String destination, String duration, double ticketPrice) {
		super();
		this.airline = airline;
		this.source = source;
		this.destination = destination;
		this.duration = duration;
		this.ticketPrice = ticketPrice;
		System.out.println("Flight object created and initailzed by parametrized constructor");
	}
	
	@Override
	public String toString() {
		return "Flight [airline=" + airline + ", source=" + source + ", destination=" + destination + ", duration="
				+ duration + ", ticketPrice=" + ticketPrice + "]";
	}
	public static void main(String[] args) {
		//Flight flight = new Flight();
		//flight.setDetails();
		//flight.displayDetails();
		Flight f1 = new Flight("Indigo", "Delhi", "Mumbai", "02:00", 2000);
		System.out.println(f1);
	}
}
