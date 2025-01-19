package com.test;

interface Drawable{  
     void draw();  
      default void msg(){
	    System.out.println("default method");
	    }  
      
      private void m1() {
    	  System.out.println("Private method");
      }
}  


class Rectangle implements Drawable{ 
	
   public void draw(){
	System.out.println("drawing rectangle");}  
   }  

public class InterfaceDemo {
	
	
	public static void main(String[] args) {
		Drawable d=new Rectangle();
		d.msg();
		
		
		d.draw();
		System.out.println("\n");
		Rectangle r=new Rectangle();
		r.draw();
		r.msg();
		
	}
  
}
