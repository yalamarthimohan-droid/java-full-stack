package com.constructors;

public class Counting {
	static int count;
	Counting(){
		count++;
		System.out.println("defult");
	}
//	Counting(int count){
//	
//		System.out.println("perametroized");
//		this.count=count;
//		
//	}
//	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Counting C=new Counting();
		Counting C1=new Counting();
		System.out.println(count);
		C.display();
		C1.display();
		

	}
	void display() {
		System.out.println("count of the print statement:"+count);
	}

}
