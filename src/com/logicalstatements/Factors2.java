package com.logicalstatements;
import java.util.Scanner;

public class Factors2 {
	static void factors2(int n) {
		for(int i=2;i<=n;i++) {
			if(n%i==0) {
				System.out.println(i);
				
			}
			
		}
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		
		
		factors2(n);
		

	}

}
