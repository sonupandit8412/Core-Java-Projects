package com.string;

public class RemoveSpacelChar {

	public static void main(String[] args) {

		String str= "This#string%contains^special*+-/!~characters&.!";   

		String str1="Kumar@#1234$";
		
		str = str.replaceAll("[^a-zA-Z0-9]", " "); 
		
		str1=str1.replaceAll("[^a-zA-Z0-9]","");

		System.out.println(str1);
		System.out.println(str);
	}

}
