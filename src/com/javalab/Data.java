package com.javalab;

public class Data {
	
	int age=20;
	long phoneno=9014241948L;
	float hight=5.8F;
	double weight=55.567;
	char gender='M';
	boolean circketer =true;
	void display() {
		System.out.println(age);
		System.out.println(phoneno);
		System.out.println(hight);
		System.out.println(weight);
		System.out.println(gender);
		System.out.println(circketer);
	}
	public static void main(String[] args) {
		Data D = new Data();
		D.display();
		}

}
