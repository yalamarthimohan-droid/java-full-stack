package com.constructors;

public class Student1 {
	int rollno;
	String name;
	String branch;
	Student1(int rollno,String name){
		System.out.println("two arg constructure");
		this.rollno=rollno;
		this.name=name;
	}
	Student1(Student1 S,String branch){
		System.out.println("three arg constructure");
		this.rollno=S.rollno;
		this.name=S.name;
		this.branch=branch;
		
	}
	
	Student1(Student1 S){
		System.out.println("Final");
		this.rollno=S.rollno;
		this.name=S.name;
		this.branch=S.branch;
		
	}
	void display() {
		System.out.println("rollno:"+rollno);
		System.out.println("name:"+name);
		System.out.println("branch:"+branch);
		
	}


	public static void main(String[] args) {
		Student1 S = new Student1(296,"mohan");
		S.display();
		Student1 S1 = new Student1(S,"EEE");
		S1.display();
		
		Student1 S2 = new Student1(S1);
		S2.display();

	}

}
