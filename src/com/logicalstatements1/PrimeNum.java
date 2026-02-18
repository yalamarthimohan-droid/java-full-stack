package com.logicalstatements1;

import java.util.Scanner;

public class PrimeNum {
	static boolean primenum(int n) {
	    if (n==0||n== 1) {
	        return false;
	    }

	    for (int i = 2; i * i <= n; i++) {
	        if (n % i == 0) {
	            return false;
	        }
	    }
	    return true;
	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		if(primenum(n)) {
			System.out.println(n+"prime number");
		}else {
			System.out.println(n+"not a prime");
		}
		
		
	
    sc.close();
	}

}
