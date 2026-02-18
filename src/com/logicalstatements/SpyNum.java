package com.logicalstatements;

import java.util.Scanner;

public class SpyNum {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int sum=0;
		int prod=1;
		int r=0;
		int n1=n;
		while(n!=0) {
			r=n%10;
			n=n/10;
			
			sum=sum+r;
			
		}
		System.out.println(sum);
		while(n1!=0) {
			r=n1%10;
			n1=n1/10;
			prod=prod*r;
			
		}
		System.out.println(prod);
		if(sum==prod) {
			System.out.println( "it is a spynum");
			
		}else {
			System.out.println("it is not a spynum");
		}
		
		
		
sc.close();
	}

}
