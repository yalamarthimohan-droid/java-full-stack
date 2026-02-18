package com.logicalstatements;

public class ReversePrime {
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
		for(int i=1;i<=50;i++) {
			if(isprime(i)) {
				System.out.print(i+" ");
			}
		}
		System.out.println("reverse");
		for(int i=50;i>=1;i--) {
			if(isprime(i)) {
				System.out.print(i+" ");
			}
			
		}

	}

}
