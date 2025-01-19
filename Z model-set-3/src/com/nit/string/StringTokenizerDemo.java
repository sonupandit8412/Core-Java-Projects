package com.nit.string;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		
		String str="My name is sonu kumar pandit";
		
		StringTokenizer st=new StringTokenizer(str," ");
		
		while(st.hasMoreElements()) {
			System.out.println(st.nextElement());
		}
	}
}
