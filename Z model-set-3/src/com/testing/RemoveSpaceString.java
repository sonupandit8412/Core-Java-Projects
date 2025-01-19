package com.testing;

public class RemoveSpaceString {

	public static void main(String[] args) {


		String str="java is   a programming   language";
		String s=" abc def\t";
		
		str=str.replaceAll(" ", "");
		System.out.println(str);
		
		s=s.strip();
		System.out.println(s);
       
	}
}
