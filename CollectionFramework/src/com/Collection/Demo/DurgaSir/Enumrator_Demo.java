package com.Collection.Demo.DurgaSir;
import java.util.*;
public class Enumrator_Demo {

	public static void main(String[] args) {
		Vector v=new Vector();
		for(int i=0; i<=10; i++) {
			v.addElement(i);
		}
		System.out.println(v);//[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
		Enumeration e=v.elements();
		while(e.hasMoreElements()) {
			Integer I=(Integer)e.nextElement();
			if(I%2==0) {
				System.out.print(I+" ");
				
			}
		}
   System.out.println(v);
	}

}
