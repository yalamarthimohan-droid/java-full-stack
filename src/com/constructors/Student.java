package com.constructors;

public class Student {
	int ID;
	String name;
	String branch;
	int marks;
	Student(int ID,String name,String branch,int marks){
	System.out.println("no arg constructor");
	this. ID=ID;
	this.name=name;
	this.branch=branch;
	this.marks=marks;

	}
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Student S = new Student(296,"mohan","EEE",600);
		Student S1= new Student(290,"venkat","EEE",500);
		S.display();
		S1.display();

	}
	void display(){
		System.out.println("student id:"+ID);
		System.out.println("student name:"+name);
		System.out.println("student branch:"+branch);
		System.out.println("student marks:"+marks);
		
		
	}

}
