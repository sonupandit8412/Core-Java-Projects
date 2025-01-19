package com.testing;

import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class StringLineByLine {

	public static void main(String[] args) {
		
		String str="My name is sonu kumar";
		str=str.toLowerCase();
		
		StringTokenizer st=new StringTokenizer(str);
	    
		Set<String> f=new TreeSet<>();
		
		while(st.hasMoreElements()) {
			f.add(st.nextToken());
		}
	 //   Collections.sort(f);
	    System.out.println("After Sorting : "+f);
	}

}
