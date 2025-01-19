package com.Collection.Demo.DurgaSir;
import java.util.*;
public class Cursor_Demo {

	public static void main(String[] args) {
		Vector v=new Vector();
		Enumeration e=v.elements();
		Iterator I=v.iterator();
		ListIterator l=v.listIterator();
        
		System.out.println(e.getClass().getName());
		System.out.println(I.getClass().getName());
		System.out.println(l.getClass().getName());
	}

}
