package com.nit.string;

public class EqualsMethodString {

	public static void main(String[] args) {
		
		String s1="sonu";
		String s2="sonu";
		String s3=new String("sonu");
		String s4=new String("sonu");
		String s5=new String(s2);
		
		
		System.out.println(s1==s2);
		System.out.println("s1.equals(s2) : "+s1.equals(s2));
		System.out.println();
		
		System.out.println(s1==s3);
		System.out.println("s1.qeuals(s3) : "+s1.equals(s3));
		System.out.println();
		
		System.out.println(s3==s4);
		System.out.println("s3.equals(s4) : "+s3.equals(s4));
		System.out.println();
		
		System.out.println(s1==s5);
		System.out.println("s1.equals(s5) : "+s1.equals(s5));
	}

}
