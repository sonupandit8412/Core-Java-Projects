package com.nit.sk.exception;

public class Demo {

	public static void main(String[] args) {
		try {
		System.out.println("in try 1");
		}
    catch(Exception e){
    	System.out.println("in catch 1");
        }
		try {
			System.out.println("in try 2");
			}
	    catch(Exception e){
	    	System.out.println("in catch 2");
	        }
	}

}
