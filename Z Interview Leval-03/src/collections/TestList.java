package collections;

import java.util.*;
import java.util.List;

public class TestList {

	public static void main(String[] args) {
		System.out.println("===========ArrayList=======");
		List l1=new ArrayList();
		l1.add("aarti");
		l1.add("sonu");
		l1.add("pooja");
		l1.add(10);
		l1.add(null);
		l1.add(30);
		l1.add("sonu");
		System.out.println(l1);
		
		System.out.println("===========LinkedList=========");
		LinkedList l2=new LinkedList();
		l2.add("aarti");
		l2.add("pooja");
		l2.add("sonu");
		l2.add(10);
		l2.add(null);
		l2.add(30);
		l2.add("sonu");
		System.out.println(l2);
		l2.addFirst("xxx");
		l2.addLast("1000");
		l2.removeFirst();
		l2.removeLast();
		System.out.println(l2);
		System.out.println(l2.getFirst());
		System.out.println(l2.getLast());
		
		System.out.println("============Vectoir=========");
		Vector v=new Vector();
		v.addElement("aarti");
		v.addElement("pooja");
		v.addElement("sonu");
		v.addElement(10);
		v.addElement(null);
		v.addElement(30);
		v.addElement("sonu");
		System.out.println(v);
		v.removeElementAt(6);
		v.removeElement(10);
		v.removeAllElements();
		System.out.println(v);
		
		System.out.println("============Stack===========");
		Stack s=new Stack();
		s.push("aaa");
		s.push(null);
		s.push(10);
		s.push(30);
		s.push(50);
		s.push("xxx");
		System.out.println(s);
		s.peek();
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s.empty());
		System.out.println(s.search(30));
		
		}

}

























