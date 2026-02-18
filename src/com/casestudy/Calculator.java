package com.casestudy;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int a = sc.nextInt();
		System.out.println("enter b value");
		int b = sc.nextInt();
		System.out.println("Enter choice like +, -, *, /");
		char choise = sc.next().charAt(0);
		switch (choise) {
		case '+':
			System.out.println(a + "+" + b + "=" + (a + b));
			break;
		case '-':
			System.out.println(a + "-" + b + "=" + (a - b));
			break;
		case '*':
			System.out.println(a + "*" + b + "=" + (a * b));
			break;
		case '%':
			System.out.println(a + "%" + b + "=" + (a % b));
			break;
		}

	}

}
