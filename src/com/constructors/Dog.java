package com.constructors;
class Animal{
	String type;
	Animal(){
		System.out.println("defult");
	}
	Animal(String type){
		System.out.println("type");
		this.type=type;
	}
	public static void main(String[]args) {
		System.out.println("main ");
	}
}

public class Dog extends Animal{
	String name;

	Dog(){
		System.out.println("dog ");
	}
	Dog(String name){
		super();
		System.out.println("peramitorized");
		this.name=name;
	}	
		

	public static void main(String[] args) {
		System.out.println("main method started");
		Dog D = new Dog("sample");
		Dog D1 = new Dog("huskey");
		D1.display();
		D.display();
		

	}
	void display() {
		System.out.println("dog name:"+name);
		System.out.println(name);
	}

}
