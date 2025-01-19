package com.test;

class Mul{
	
	int x=10;
	public void m1() {
		System.out.println("Super class");
	}
}


public class Addition extends Mul{
	
	int x=12;
	
	public void m1() {
		System.out.println("Sub class");
	}

	public static void main(String[] args) {
		
		Mul m1=new Mul();
		
		Mul m2=new Addition();
		
		Addition add=new Addition();
		
//     Addition add2=(Addition) new Mul();
        
        m1.m1();
        m2.m1();
        add.m1();
        
        System.out.println(m1.x);
        System.out.println(m2.x+" "+add.x);
	}

}
