package com.logicalstatements;
import java.util.Scanner;


public class PrimeRange {
	static boolean primerange(int n) {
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
		System.out.println("enter the first num: ");
		int a=sc.nextInt();
		System.out.println("enter the second num: ");
		int b=sc.nextInt();
		for(int i=a;i<=b;i++) {
			if(primerange(i)) {
				System.out.println(i+" ");
			}
		}
		

	}

}
