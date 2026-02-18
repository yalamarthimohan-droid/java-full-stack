package com.javalab;

public class Student1 {
	int rollno;
	String name;
	int marks;
	char ispassed;
    void display() {
    	Student1 s1 =new Student1();
    	
        System.out.println(rollno);
        System.out.println(name);
        System.out.println(marks);
        System.out.println(ispassed);
    	
		
	}
    

	public static void main(String[] args) {
		Student1 s1 = new Student1();
		Student1 s2 = new Student1();
		Student1 s3 = new Student1();
		
		s1.rollno=296;
		s1.name="mohan";
		s1.marks=92;
		s1.ispassed='p';
		s1.display();
		System.out.println("----------------");
		s2.rollno=297;
		s2.name="sohan";
		s2.marks=92;
		s2.ispassed='p';
		s2.display();
		System.out.println("----------------");
		s3.rollno=295;
		s3.name="soh";
		s3.marks=92;
		s3.ispassed='p';
		s3.display();		
        

	}

}
