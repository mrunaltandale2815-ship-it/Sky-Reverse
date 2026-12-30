package com.itvedant.flightmodeloop.models;

public class Main {
	public static void main(String[] args) {
		Passenger p1 = new Passenger();
		
		p1.setName("Pravin");
		p1.setAge(22);
		p1.setPassportNo("AB1543");
		
		System.out.println("Passenger Name: "+p1.getName());
		System.out.println("Passenger Age: "+p1.getAge());
		System.out.println("Passenger passport number: "+p1.getPassportNo());
		
	}
}
