package com.RegulaEx.Durga;

import java.util.regex.*;

public class RegExMethod {

	public static void main(String[] args) {
		System.out.println("---[abc]---");
		Pattern p=Pattern.compile("[abc]");
		Matcher m=p.matcher("a3b#k@9Z");
		
		
		while(m.find()) {
			System.out.println(m.start()+"...."+m.group());
			
	}
		System.out.println("---[^abc]---");
		
		Pattern p1=Pattern.compile("[^abc]");
		Matcher m1=p1.matcher("a3b#k@9Z");
		
		while(m1.find()) {
			System.out.println(m1.start()+"...."+m1.group());
	}
        System.out.println("---[a-z]---");
		
		Pattern p2=Pattern.compile("[a-z]");
		Matcher m2=p2.matcher("a3b#k@9Z");
		
		while(m2.find()) {
			System.out.println(m2.start()+"...."+m2.group());
	}
		
        System.out.println("---[0-9]---");
		
		Pattern p3=Pattern.compile("[0-9]");
		Matcher m3=p3.matcher("a3b#k@9Z");
		
		while(m3.find()) {
			System.out.println(m3.start()+"...."+m3.group());
	}
		
        System.out.println("---[a-zA-Z0-9]---");
		
		Pattern p4=Pattern.compile("[a-zA-Z0-9]");
		Matcher m4=p4.matcher("a3b#k@9Z");
		
		while(m4.find()) {
			System.out.println(m4.start()+"...."+m4.group());
	}
		
        System.out.println("---[^a-zA-Z0-9]---");
		
		Pattern p5=Pattern.compile("[^a-zA-Z0-9]");
		Matcher m5=p5.matcher("a3b#k@9Z");
		
		while(m5.find()) {
			System.out.println(m5.start()+"...."+m5.group());
	}
   }
}









