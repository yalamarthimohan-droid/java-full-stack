package com.constructors;

public class Wellcome {
	Wellcome(){
		System.out.println("wellcome to java");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Wellcome W = new Wellcome();
		W.display();
		

	}
	void display() {
		System.out.println("wellcome");
	}

}
