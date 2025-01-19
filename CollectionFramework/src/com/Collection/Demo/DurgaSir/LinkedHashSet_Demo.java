package com.Collection.Demo.DurgaSir;
import java.util.*;
public class LinkedHashSet_Demo {

	public static void main(String[] args) {
		LinkedHashSet l=new LinkedHashSet();
		l.add("B");
		l.add("C");
		l.add("D");
		l.add("Z");
		l.add(null);
		l.add(10);
		
		System.out.println(l.add("Z"));//false
		System.out.println(l);//[B, C, D, Z, null, 10][insertion order preserved]
		

	}

}
