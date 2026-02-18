package com.logicalstatements;
import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter (1-7) days");
		int days = sc.nextInt();
		
		switch(days) {
		case 1->System.out.println("monday");
		case 2->System.out.println("tuesday");
		case 3->System.out.println("wednesday");
		case 4->System.out.println("thursday");
		case 5->System.out.println("friday");
		case 6->System.out.println("saturday");
		case 7->System.out.println("sunday");
		
		}
//		System.out.println(days);

	}

}
