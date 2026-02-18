package com.constructors;

class Box {
    int length, width, height;

    // Default constructor
    Box() {
    	System.out.println("no arg constructures");
    }

    // Parameterized constructor
    Box(int l, int w, int h) {
    	System.out.println("perametrized");
        length = l;
        width = w;
        height = h;
    }

    void volume() {
        System.out.println("Volume = " + (length * width * height));
    }

    public static void main(String[] args) {
    	System.out.println("main method started");
        Box b1 = new Box();          // Calls default constructor
        Box b2 = new Box(2, 3, 4);   // Calls parameterized constructor

        b1.volume();
        b2.volume();
    }
}

	