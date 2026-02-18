package com.methods;
import java.util.Scanner;

public class DemoMothods3 {


	    void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a and b:");
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		
		double sum=addition(a,b);
		System.out.println(sum);
		double sub = subtraction(a,b);
		System.out.println(sub);
		double mul = multiplication(a,b);
		System.out.println(mul);
		
	    sc.close();
		

	}
	double addition(double a,double b){
		System.out.println("sum of a and b:"+(a+b));
		return a+b;
		
		
	}
	double subtraction(double a,double b) {
		System.out.println("subtraction of a and b:"+(a-b));
		return a-b;
	}
	double multiplication(double a,double b) {
		System.out.println("multiplication of a and b:"+(a*b));
		return a*b;
	}

}
