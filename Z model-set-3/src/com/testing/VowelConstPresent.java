package com.testing;

public class VowelConstPresent {
	
	public static boolean containsVowCons(String str) {
		
		return str.toLowerCase().matches(".*[aeiou].*");
	}
	

	public static void main(String[] args) {

		System.out.println(containsVowCons("Hello"));
		System.out.println(containsVowCons("TV")); //false
		
	}
}





