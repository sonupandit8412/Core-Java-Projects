package com.Collection.Demo.DurgaSir;
import java.util.*;
import java.lang.*;
public class TreeSet_Demo04 {

	public static void main(String[] args) {
		TreeSet t=new TreeSet(new MyComprator3());
		t.add("A");
		t.add(new StringBuffer("ABC"));
		t.add(new StringBuffer("AA"));
		t.add("XX");
		t.add("ABCD");
		
		System.out.println(t);//[A,AA,ABC,ABCD,XX]

	}

}
