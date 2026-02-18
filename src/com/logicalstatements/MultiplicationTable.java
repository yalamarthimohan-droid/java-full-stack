package com.logicalstatements;
import java. util.Scanner;

public class MultiplicationTable {
	static void multiplication(int n) {
		for(int i=1;i<=10;i++) {
			
			System.out.println(n*i);
			
		}
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		multiplication(n);

	}

}
