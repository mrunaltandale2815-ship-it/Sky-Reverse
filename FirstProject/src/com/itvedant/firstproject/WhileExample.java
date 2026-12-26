package com.itvedant.firstproject;
import java.util.Scanner;

public class WhileExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of Passengers: ");
		int n = sc.nextInt();
		
		int i = 1;
		
		while(i <= n) {
			System.out.println("\nPassengers: "+i);
			System.out.println("Enter Name: ");
			String name = sc.next();
			System.out.println("Enter Age: ");
			int age = sc.nextInt();

			System.out.println(i+" Passenger Name: "+name);
			System.out.println("Age: "+age);
			i++;
		}
		sc.close();
	}
	
}
