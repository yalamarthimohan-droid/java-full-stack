package com.mohanjavaproject1;

public class Bike {
	Bike b;
	int num=2002;
	String name="duke";
	@Override
	protected void finalize() throws Throwable {
		System.out.println("fainalized method");
	}

	public static void main(String[] args) {
		
		System.out.println("main method started");
		Bike b1 = new Bike();
		Bike b2 = new Bike();
		Bike b3 = new Bike();
		Bike b4 = new Bike();
		System.out.println("main method ended");
		System.out.println(b1.num);
		System.out.println(b2.name);
        b3=null;
	    System.out.println(b3);
	    System.out.println(b1);
		System.out.println(b2);
		System.out.println(b4);
		b4=b1;
		System.out.println(b1);
		b1.b=b2;
		b2.b=b1;
		b1=null;
		b2=null;
		new Bike();
		System.out.println(b1);
		System.out.println(b2);
		
		System.gc();
		
	    

	}

}
