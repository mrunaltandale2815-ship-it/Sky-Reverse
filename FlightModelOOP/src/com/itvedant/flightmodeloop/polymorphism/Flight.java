package com.itvedant.flightmodeloop.polymorphism;

public class Flight {
	String filghtName;
	String source;
	String destination;
	double baseFare;
	
	public Flight() {
		// TODO Auto-generated constructor stub
	}

	public Flight(String filghtName, String source, String destination, double baseFare) {
		super();
		this.filghtName = filghtName;
		this.source = source;
		this.destination = destination;
		this.baseFare = baseFare;
	}

	public String getFilghtName() {
		return filghtName;
	}

	public void setFilghtName(String filghtName) {
		this.filghtName = filghtName;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public double getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(double baseFare) {
		this.baseFare = baseFare;
	}
	public double calculateFare() {
		return baseFare;
	}
	public double calculateFare(double discount) {
		return baseFare - discount;
	}

	@Override
	public String toString() {
		return "Flight [filghtName=" + filghtName + ", source=" + source + ", destination=" + destination
				+ ", baseFare=" + baseFare + "]";
	}
	public static void main(String[] args) {
		double totalFare;
//		Flight flight = new Flight("A158", "Mumbai", "Delhi", 4000);
//		System.out.println(flight);
//		totalFare = flight.calculateFare();
//		System.out.println("Total Fare before discount is Rs."+totalFare);
//		totalFare = flight.calculateFare(500);
//		System.out.println("Total Fare after discount is Rs."+totalFare);
		

		InternationalFlights internationalFlights = new InternationalFlights();
		internationalFlights.filghtName ="D265";
		internationalFlights.source = "Mumbai";
		internationalFlights.destination = "Dubai";
		internationalFlights.baseFare = 4000;
		totalFare = internationalFlights.calculateFare();
		System.out.println(internationalFlights);
		System.out.println("Total Fare is Rs."+totalFare);
		System.out.println("---------------------------");
		DomasticFilght ds = new DomasticFilght();
		ds.filghtName ="D265";
		ds.source = "Mumbai";
		ds.destination = "Delhi";
		ds.baseFare = 4000;
		totalFare = ds.calculateFare();
		System.out.println(ds);
		System.out.println("Total Fare is Rs."+totalFare);
		
		
				
	}
}
