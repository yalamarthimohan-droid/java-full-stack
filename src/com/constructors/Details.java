package com.constructors;
class Book{
	String bname;
	int price;
	Book(){
		System.out.println("no arg constructures");
	}
	Book(String bname,int price){
		
		System.out.println("peramitroized");
		this.bname=bname;
		this.price=price;
		
//		this(bname,price);
	}
}
class Author extends Book{
	String Aname;
	String Astate;
	Author(){
		super();
		System.out.println("no arg constructure in child class");
		
	}
	Author(String Aname,String Astate,String bname,int price){
		super("bname",price);
		System.out.println("peramitroized in child class");
		this.Aname=Aname;
		this.Astate=Astate;
//		super.bname=bname;
//		super.price=price;
		
	}
	void display(){
		
		System.out.println("price:"+price);
		System.out.println("Author name:"+Aname);
		System.out.println("book name:"+bname);
		System.out.println("author state:"+Astate);
		
	}
}

public class Details extends Author{
	

//	Details(String Aname, String Astate, String bname, int price) {
//		super(Aname, Astate, bname, price);
//	}
	public static void main(String[] args) {
		System.out.println("main method started");
//		Details D = new Details();
//		Details D1 = new Details();
		Author a = new Author("mohan","AP","manga",6000);
		a.display();

	}
	

}
