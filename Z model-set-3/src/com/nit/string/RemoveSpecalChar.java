package com.nit.string;

public class RemoveSpecalChar {

	public static void main(String[] args) {


		String str="sonu#@123$";
		
		String str1=str.replaceAll("[^a-zA-Z0-9]", "");
		
		System.out.println(str1);

	}

}
