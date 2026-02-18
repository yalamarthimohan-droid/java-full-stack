package com.javalab;

public class Sample {
	static int a;
	float b;
	void display()
	{
		System.out.println("float:"+b);
		mohan();
		
	}
	static void mohan() {
		System.out.println("int:"+a);
	}
	
	

	public static void main(String[] args) {
		Sample S = new Sample();
		
		
		S.display();

	}

}
