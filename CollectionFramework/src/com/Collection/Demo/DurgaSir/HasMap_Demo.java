package com.Collection.Demo.DurgaSir;
import java.util.*;
public class HasMap_Demo {

	public static void main(String[] args) {
		HashMap h=new HashMap();
		h.put("Chiranjivi",700);
		h.put("Balaya",800);
		h.put("Venaktesh",200);
		h.put("Nagajuna",500);
		System.out.println(h);//{Chiranjivi=700, Balaya=800, Venaktesh=200, Nagajuna=500}
        System.out.println();
		System.out.println(h.put("Chiranjivi",1000));
		
		 System.out.println();
		Set s=h.keySet();
		System.out.println(s);
		
		 System.out.println();
		Collection c=h.values();
		System.out.println(c);
		
		 System.out.println();
		Set s1=h.entrySet();
		System.out.println(s1);
		
		 System.out.println();
		Iterator itr=s1.iterator();
		System.out.println(itr);
	}
}
