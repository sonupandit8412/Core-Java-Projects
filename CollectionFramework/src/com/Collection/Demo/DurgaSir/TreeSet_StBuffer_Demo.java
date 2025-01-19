package com.Collection.Demo.DurgaSir;
import java.util.*;
public class TreeSet_StBuffer_Demo {

	public static void main(String[] args) {
		TreeSet t=new TreeSet();
        t.add(new StringBuffer("A"));
        t.add(new StringBuffer("Z"));
        t.add(new StringBuffer("E"));
        t.add(new StringBuffer("B"));
        
        System.out.println(t);//[A, B, E, Z]
	}

}
