package com.itvedant.flightmodeloop.polymorphism;

public class InternationalFlights extends Flight{
	double taxRate = 0.10;
	double visaFee = 2000;
	public InternationalFlights() {
		System.out.println("International Flights created using zero constructor");
	}
	public double calculateFare() {
		System.out.println("Tax rate for International flight is: "+taxRate*100+"% ");
		System.out.println("Visa fees for international filght is: "+visaFee);
		return baseFare + (baseFare * taxRate) + visaFee;
	}
}
