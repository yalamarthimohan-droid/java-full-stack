package com.javalab;

public class Student {
	int a;
	String b;
	short c;
	long d;
	byte e;
	float f;
	double g;
	char h;
	boolean i;
	
	void display() {
		
	    System.out.println("int:"+a);
		System.out.println("String:"+b);
		System.out.println("short:"+c);
		System.out.println("long:"+d);
		System.out.println("byte:"+e);
		System.out.println("float:"+f);
		System.out.println("char:"+h);
		System.out.println("boolean:"+i);
		System.out.println("double:"+g);
	}
	static void mohan() {
    	Student S = new Student();
		
		
	    S.display();
	}
	public static void main(String[] args) {
		mohan();
		
		}

}
