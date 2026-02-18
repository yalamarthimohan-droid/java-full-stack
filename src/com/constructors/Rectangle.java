package com.constructors;

public class Rectangle {
	int length;
	int breadth;
	int area;
	Rectangle(int length,int breadth){
		System.out.println("peramitroized");
		this.length=length;
		this.breadth=breadth;
	}
	void show() {
		area=length*breadth;
		System.out.println("area of rectangle:"+area);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Rectangle R = new Rectangle(200,50);
		R.show();

	}

}
