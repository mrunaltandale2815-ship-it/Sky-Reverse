package com.itvedant.firstproject;

import java.util.Scanner;

public class FlightBookings {
	public static void main(String[] args) {
		String source;
		String destination;
		byte noOfPassengers;
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter Filght Booking Details:");
		System.out.println("Enter source , destination and no. of passengers: ");
		source = sc.next();
		destination = sc.next();
		noOfPassengers = sc.nextByte();
		String[] passengersName = new String[noOfPassengers];
		byte[] passengersAge = new byte[noOfPassengers];
		System.out.println("Enter Name of "+noOfPassengers+" Passengers name and age: ");
		for(int i = 0; i < noOfPassengers; i++) {
			System.out.print("Enter Name: ");
			passengersName[i] = sc.next();
			System.out.print("Enter Age: ");
			passengersAge[i] = sc.nextByte();
		}
		System.out.println("Following Passengers are traviling from "+source+" to "+destination+" :");
		for(byte i = 0; i < noOfPassengers; i++) {
			System.out.println("Passenger Name : "+passengersName[i]+" Age: "+passengersAge[i]);
		}
	}

}
