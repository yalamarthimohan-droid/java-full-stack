package com.methods;

import java.util.Scanner;

public class DemoMethods2 {
	

	    void main() {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("enter radius");
		double radius=sc.nextDouble();
		System.out.println("area of circle:"+getAreaofcircle(radius));
		
		System.out.println("enter base:");
		double base=sc.nextDouble();
		System.out.println("enter height");
		double height=sc.nextDouble();
		System.out.println("area of triangle:"+getAreaoftriangle(base,height));
		
		System.out.println("enter side");
		double side=sc.nextDouble();
		System.out.println("area of square:"+getAreaofsquare(side));
		
		System.out.println("enter length");
		double length=sc.nextDouble();
		System.out.println("enter bredth");
		double breadth=sc.nextDouble();
		System.out.println("area of rectangle:"+getAreaofrec(length,breadth));
		
		sc.close();

	}
	double getAreaofcircle(double r){
		double arcir=Math.PI*r*r;
		return arcir;
		
		
	}
	double getAreaoftriangle(double b,double h) {
		double artri=0.5*b*h;
		return artri;
	}
	double getAreaofsquare(double s) {
		double arsq=s*s;
		return arsq;
	}
	double getAreaofrec(double l,double b) {
		double arrec=l*b;
		return arrec;
	}

}
