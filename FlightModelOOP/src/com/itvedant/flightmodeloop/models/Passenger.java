package com.itvedant.flightmodeloop.models;

public class Passenger {
	private String name;
	private int age;
	private String passportNo;
	
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getPassportNo() {
		if(passportNo != null) {
			return "Hidden for security";
		}else {
			return "Not Available";
		}
	}
	public void setName(String name) {
		if(name != null) {
			this.name = name;
		}else {
			System.out.println("Invalid Name !");
		}
	}
	public void setAge(int age) {
		if(age > 0 && age < 120) {
			this.age = age;
		}else {
			System.out.println("Invalid Age !");
		}
	}
	public void setPassportNo(String passportNo) {
		if(passportNo != null && passportNo.length() >= 6) {
			this.passportNo = passportNo;
		}else {
			System.out.println("Invalid Passport Number");
		}
	}
	
}
