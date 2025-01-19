package com.Collection.Demo.DurgaSir;
//import java.lang.*;
import java.util.*;
public class TreeSet_Comperator {

	public static void main(String[] args) {
		TreeSet t=new TreeSet(new MyComprator());
        t.add(10);
        t.add(0);
        t.add(15);
        t.add(5);
        t.add(20);
        t.add(20);
      
        
        System.out.println(t);//[20, 15, 10, 5, 0]
	}
}
