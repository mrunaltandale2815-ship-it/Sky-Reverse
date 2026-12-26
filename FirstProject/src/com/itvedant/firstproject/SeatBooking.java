package com.itvedant.firstproject;

import java.util.Scanner;

public class SeatBooking {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of passengers: ");
		int n = sc.nextInt();
		sc.nextLine();
		String[][] seats = new String[6][2];
		System.out.println("Flight Seats Structure (6 rows, 2 column): ");
		for(int i = 0; i < seats.length; i++) {
			for(int j = 0; j < seats[i].length; j++) {
				System.out.print("[Empty] ");
			}
			System.out.println();
		}
		for(int k = 1; k <= n; k++) {
			System.out.println("\n Passengers: "+k);
			System.out.println("Enter Name: ");
			String name = sc.next();
			System.out.println("Enter row(1-6): ");
			int row = sc.nextInt();
			System.out.println("Enter column(1-2): ");
			int col = sc.nextInt();
			sc.nextLine();
			row = row - 1;
			col = col - 1;
			if(seats[row][col] == null) {
				seats[row][col] = name;
				System.out.println(" seats booked !");
			}else {
				System.out.println("seats are already booked !");
				k--;
			}			
		}
		System.out.println("Final seat map: ");
		System.out.println("       c1         c2");
		for(int i = 0; i < seats.length; i++) {
			System.out.print("R"+(i+1)+" ");
			for(int j = 0; j < seats[i].length; j++) {
				if(seats[i][j] == null) {
					System.out.print("[Empty] ");
				}else {
					System.out.print("["+seats[i][j]+"] ");
				}
			}
			System.out.println();
		}
	}
}
