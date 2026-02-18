package com.casestudy;

public class Student {
	int rollNo;
	String name;
	String course;
	Student(int rollNo){
		System.out.println("one arg constructure");
		this.rollNo=rollNo;
	}
	Student(int rollNo,String name){
		System.out.println("two arg constucture");
		this.name=name;
		this.rollNo=rollNo;
	}
	Student(int rollNo,String name,String course){
		System.out.println("three arg constructer");
		this.course=course;
		this.rollNo=rollNo;
		this.name=name;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Student S1 = new Student(296);
		Student S2 = new Student(296,"mohan");
		Student S3 = new Student(296,"mohan","EEE");
		S1.display();
		S2.display();
		S3.display();

	}
	void display() {
		System.out.println("rollno:"+rollNo);
		System.out.println("name:"+name);
		System.out.println("course:"+course);
	}

}
