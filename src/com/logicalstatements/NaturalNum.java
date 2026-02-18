package com.logicalstatements;
import java.util.Scanner;

public class NaturalNum {
	static void naturalnum(int n) {
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum=sum+i;
			
			
			
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		naturalnum(n);
		

	}

}
