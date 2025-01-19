package com.Collection.Demo.DurgaSir;
import java.util.*;
public class ListIterator_Demo {

	public static void main(String[] args) {
		LinkedList l=new LinkedList();
        l.add("Blakishana");
        l.add("Venky");
        l.add("Chiru");
        l.add("Nag");
        System.out.println(l);
        ListIterator itr=l.listIterator();
        while(itr.hasNext()) {
        	String s=(String)itr.next();
        	if(s.equals("Venky")) {
        		itr.remove();
        	}
       	else if(s.equals("Nag")) {
        		itr.add("Chintu");
        	}
        	else if(s.equals("Chiru")) {
        		itr.set("Charan");
        	}
        }
        System.out.println(l);
	}

}
