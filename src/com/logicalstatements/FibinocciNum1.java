package com.logicalstatements;

import java.util.Scanner;

public class FibinocciNum1 {
	static int fibinocci(int n) {
		int n1=0;
		int n2=1;
		int n3;
		if(n==1) {
			return n1;
		}
		else if(n==2){
			return n2;
			
		}
		else {
			for(int i=3;i<=n;i++) {
				n3=n1+n2;
				n1=n2;
				n2=n3;
				
			}
		}
	
	return n2;		
	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		
		
			
			
			
		int result=fibinocci(n);
		System.out.println(n+" "+result);
		
		
		

	}

}
