package com.string;

public class EquelsMethod {

	public static void main(String[] args) {
		
		String s1="sonu";
		String s2=new String("sonu");
		String s3="sonu";
		String s5=new String("sonu");
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		System.out.println();
		System.out.println(s1==s3);
		System.out.println(s1.equals(s3)+" "+s1.hashCode()+" "+s2.hashCode());
        
		String s4=s3+s2+s1;
		System.out.println(s4);
		System.out.println(s2==s5);
		System.out.println(s2.equals(s5));
	}

}
