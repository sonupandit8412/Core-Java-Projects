package com.Collection.Demo.DurgaSir;
import java.util.*;
public class Vector_Demo {

	public static void main(String[] args) {
		Vector v=new Vector();
		System.out.println(v.capacity());
		
		for(int i=1; i<=10; i++) {
			v.addElement(i);
		}
        System.out.println(v);
        v.addElement("A");
        System.out.println(v.capacity());
       
        
	}
}
