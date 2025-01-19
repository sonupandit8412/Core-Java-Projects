package com.Collection.Demo.DurgaSir;
import java.util.*;
public class LinkedList_Demo {

	public static void main(String[] args) {
        LinkedList l=new LinkedList();
        
        l.add("Durga");
        l.add(30);
        l.add(null);
        l.add("Durga");//[Durga,30,null,Durga]
        l.set(0,"Soft");//[Soft,30,null,Durga]
        l.add(0,"Venky");//[Venky,soft,30,null,Durga]
        l.removeLast();//[Venky,soft,30,null]
        l.removeFirst();//[soft,30,null,Durga]
        l.addFirst("CCC");////[Venky,soft,30,null,Durga]
 //      l.removeAll(l);
 //       l.clear();
        l.remove(2);
 //       l.retainAll(l);
 //       l.contains(l);
        
        System.out.println(l);//[CCC,soft,null]
	}

}
