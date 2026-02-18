package com.logicalstatements;

import java.util.Scanner;

public class FactorialNum {
	static int factorial(int n) {
		int fact=1;
		if(n==0||n==1) {
			return 1;
		}
		for(int i=n;i>=1;i--) {
			fact=fact*i;
		}
	return fact;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		
		int a = factorial(n);
		System.out.println(a);
		

	}

}
