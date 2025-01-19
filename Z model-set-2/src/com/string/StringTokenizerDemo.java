package com.string;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {

		String str="My Name is sonu kumar pandit";
		
		StringTokenizer st=new StringTokenizer(str," ");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
		System.out.println();
		StringTokenizer st2=new StringTokenizer("my,box,is,l-box", ",");
		//System.out.println(st2.nextToken());
		while(st2.hasMoreTokens()) {
			System.out.println(st2.nextToken());
		}  
		System.out.println();
		
		StringTokenizer st3=new StringTokenizer("13-03-2000","-");
		while(st3.hasMoreElements()) {
			System.out.println(st3.nextElement());
		}  
	}  
}  
