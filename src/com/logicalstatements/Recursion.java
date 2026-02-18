package com.logicalstatements;

import java.util.Scanner;

public class Recursion {
	static int factorial(int n) {
	    if (n == 1) {
	        return 1;
	    }
	    for (int i = 1; i <=n-2; i++) {
	    	System.out.print(i+" ");
	        
	    }
	    return n * factorial(n-1);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		System.out.println(factorial(n));
		
//		factorial(i);
		
		
		
		
		

	}

}
