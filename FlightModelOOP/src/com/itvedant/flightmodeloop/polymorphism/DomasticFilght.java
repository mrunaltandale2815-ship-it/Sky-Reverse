package com.itvedant.flightmodeloop.polymorphism;

public class DomasticFilght extends Flight {
	double taxRate = 0.05;
	public DomasticFilght() {
		System.out.println("Domastic Flights Created with zero constructor");
	}

	public double calculateFare() {
		System.out.println("Tax rate for domastic flight is: "+taxRate*100+"% ");
		return baseFare + (baseFare * taxRate);
	}
}
