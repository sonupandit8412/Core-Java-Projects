package com.today.sk;

public class FindVC {

	public static void main(String[] args) {
		int vCount=0, cCount=0;
		
		String str="aeiou";
		str=str.toLowerCase();
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' 
					|| str.charAt(i)=='o' || str.charAt(i)=='u') {
			vCount++;
		}
			else {
				cCount++;
			}
		}
		System.out.println("Numbers of Vowels is -> "+vCount);
		System.out.println("Number of Consonent is -> "+cCount);
	}

}
