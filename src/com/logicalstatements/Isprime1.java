package com.logicalstatements;
import java.util.Scanner;

public class Isprime1 {
	static boolean isprime(int n) {
		if(n==0||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
				
			}
		}
	return true;	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		if(isprime(n)) {
			System.out.println(n+" is prime");
		}else {
			System.out.println(n+" is not prime");
		}

	}

}
