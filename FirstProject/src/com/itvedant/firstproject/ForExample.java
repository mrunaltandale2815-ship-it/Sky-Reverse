package com.itvedant.firstproject;
import java.util.Scanner;

public class ForExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of Passengers: ");
		int n = sc.nextInt();
		
		for(int i = 1; i <= n; i++) {
			System.out.println("\nPassengers: "+i);
			System.out.println("Enter Name: ");
			String name = sc.next();
			System.out.println("Enter Age: ");
			int age = sc.nextInt();

			System.out.println(i+" Passenger Name: "+name);
			System.out.println("Age: "+age);
		}
		sc.close();
	}
	
}
