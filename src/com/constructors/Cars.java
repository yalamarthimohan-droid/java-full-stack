package com.constructors;

class vehicals {
	int rigesterNumber;
	double price;


	vehicals(double price,int rigesterNumber ) {
		System.out.println("peramitorized constructure");
		this.price = price;
		this.rigesterNumber = rigesterNumber;

	}
	vehicals(vehicals v){
		this.price=v.price;
		this.rigesterNumber=v.rigesterNumber;
	}
}

public class Cars extends vehicals {
	String modal;
	String ownerName;
	
	Cars(String modal,String ownerName,int registerNumber,double price){
		super(40000,9989);
		System.out.println("four arg constructer");
		this.modal=modal;
		this.ownerName=ownerName;
//		super.price=price;
//		super.rigesterNumber=rigesterNumber;
//		
	}
	Cars (Cars v) {
		super(v);
		this.ownerName=v.ownerName;
		this.modal=v.modal;
		
	}

	public static void main(String[] args) {
		System.out.println("main mrthod sarted");
		Cars C = new Cars("mohan","desire",4000000,9989);
		C.display();
		Cars C1 = new Cars(C);
		C1.display();
		

	}

	void display() {
		System.out.println("price:"+price);
		System.out.println("rigesterNumber:"+rigesterNumber);
		System.out.println("modal:"+modal);
		System.out.println("ownerName:"+ownerName);
	}

}
