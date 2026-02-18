package com.javalab;

public class Demo {
	static int a=12;
	String b="mohan";
	static 
	{
		
		System.out.println("int:"+a);
		mohan();
	}
	{
		Demo D1 = new Demo();
		System.out.println("String:"+b);
	}
	static void mohan() {
		
		System.out.println("int:"+a);
	}
    void siva() {
    	
    	System.out.println("String:"+b);
    }
	
	public static void main(String[] args) {
		Demo D = new Demo();
		
//		D.siva();

	}

}
