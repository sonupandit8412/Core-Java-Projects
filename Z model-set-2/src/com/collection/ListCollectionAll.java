package com.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class ListCollectionAll {

	public static void main(String[] args) {
		System.out.println("=========ArrayList=======");
        ArrayList al=new ArrayList();
        al.add("sonu");
        al.add(null);
        al.add(45);
        al.add("pooja");
        al.add(10);
        al.add("sonu");
        
        System.out.println(al);
//		al.addAll(1,al);
//		System.out.println(al);
		al.addAll(al);
		System.out.println(al);
        al.remove(null);
        System.out.println(al);
        al.retainAll(al);
        System.out.println(al);
        System.out.println(al.retainAll(al));
        System.out.println(al.contains("sonu"));
        System.out.println(al.contains("p")+"  "+al.contains(null)+"  "+al.contains(null));
        al.remove("sonu");
        System.out.println(al);
        al.set(6, "janu");
        System.out.println(al);
        al.set(0, 100);
        System.out.println(al);
        System.out.println(al.get(3)+"  "+al.get(5));
        System.out.println(al.isEmpty());
        System.out.println(al.size());
        
        System.out.println("\n==========LinkedList=========");
        LinkedList ll=new LinkedList();
        ll.add("sonu");
        ll.add(null);
        ll.add(45);
        ll.add("pooja");
        ll.add(10);
        ll.add("sonu");
        
        System.out.println(ll);
        ll.addFirst("rani");
        ll.addLast("kriti");
        System.out.println(ll);
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
        
        
        System.out.println("\n=======Vector=========");
        Vector v=new Vector();
        v.add("sonu");
        v.add(null);
        v.addElement(10);
        v.addElement("saweta");
        v.addElement(0);
        System.out.println(v);
        System.out.println(v.elementAt(1));
        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
        System.out.println(v.indexOf(null));
        System.out.println(v.size());
        System.out.println(v.capacity());
        v.removeElement(0);
        System.out.println(v);
        v.removeElementAt(1);
        System.out.println(v);
        boolean e=ll.equals(v);
        System.out.println(e);
        v.removeAllElements();
        System.out.println(v);
        
        System.out.println("\n========Stack=========");
        Stack s=new Stack();
        s.push("joy");
        s.push(100);
        s.add("raj");
        s.push("mannu");
        s.push(null);  //--------------------------------------
        System.out.println(s);
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s);
        System.out.println(s.search("mannu"));
        System.out.println(s.empty());
        System.out.println(s);
        
        System.out.println("\n=========Iterator=======");
        ArrayList list=new ArrayList();
        for(int i=0; i<=10; i++) {
        	list.add(i);
        }
        System.out.println(list);
        
        Iterator itr=list.iterator();
        while(itr.hasNext()) {
        	Integer I=(Integer)itr.next();
        	if(I%2==0) {
        		System.out.println(I);
        	}
        	else {
				itr.remove();
			}
        }
    	System.out.println(list);
	}   
}    
