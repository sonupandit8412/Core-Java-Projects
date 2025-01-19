package com.durga.Object;
import java.util.*;
public class Test_toString {
	
	public String toString() {
		return "Test_toSttring";
	}

	public static void main(String[] args) {
		String s=new String("Durga");
		System.out.println(s);
		
		Integer i=new Integer(10);
		System.out.println(i);
		
		ArrayList l=new ArrayList();
		l.add("A");
		l.add("B");
		System.out.println(l);
		
		Test_toString t=new Test_toString();
		System.out.println(t);

	}

}
