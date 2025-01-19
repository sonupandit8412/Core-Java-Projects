package com.nit.logical;

public class ReverseStringPair {

	public static void main(String[] args) {


		String x="Sonu";
		String y="Kumar";
		
		System.out.println(x+" "+y);
		
		x=x+y;
		System.out.println(x);
		y=x.substring(0,x.length()-y.length());
		x=x.substring(y.length());
		
		
		System.out.println(x+" "+y);
	}
}
