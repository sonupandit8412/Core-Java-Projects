package com.Collection.Demo.DurgaSir;
import java.lang.*;
import java.util.TreeSet;
public class Comparable_Demo {

	public static void main(String[] args) {
		System.out.println("A".compareTo("K"));
		System.out.println("Z".compareTo("K"));
		System.out.println("A".compareTo("A"));
		//System.out.println("A".compareTo(null));

		TreeSet t=new TreeSet();
		t.add("K");
		t.add("Z");
		t.add("A");
		t.add("A");
		t.add("K");
		
		System.out.println(t);
	}

}
