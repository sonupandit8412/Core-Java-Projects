package mix_Coll_map;
import java.util.*;
import java.lang.*;
public class List_Mix {

	public static void main(String[] args) {
		ArrayList l=new ArrayList();
		l.add(30);
		l.add(0);
		l.add(90);
		l.add(10);
		l.add(5);
		
		System.out.println(l);//[30,0,90,10,5]
		
		l.add("Durga");
		System.out.println(l);
		l.add(null);
		System.out.println(l);
		l.add(30);
		System.out.println(l);
		l.add(99);
		System.out.println(l);
		l.add(1,"S");
		System.out.println(l);
		l.remove(9);
		System.out.println(l);
		l.remove("Durga");
		System.out.println(l);
		System.out.println("================");
		//l.get();
		System.out.println(l.get(0));
		System.out.println(l.set(1,"d"));
		
	
		System.out.println(l.indexOf(2));
		
		System.out.println(l.lastIndexOf(l));
		
		
		System.out.println("======******====");
		
		
		int i=l.size();
		System.out.println(l.size());
		System.out.println(l);
		System.out.println(l.isEmpty());
		
		l.addAll(l);
		System.out.println(l);
		System.out.println("================");
		l.contains(3);
		System.out.println(l.contains(5));
		
		System.out.println(l.containsAll(l));
		
		l.clear();
		System.out.println(l);
		
		l.removeAll(l);
		System.out.println(l);
		
		System.out.println("======List=====");
		
		ArrayList a=new ArrayList();
        a.add("A");
        a.add("B");
        a.add("D");
        a.add("C");
        a.add("A");
        
        System.out.println(a);
        a.remove("A");
        System.out.println(a);
        a.remove(1);
        System.out.println(a);
       // a.get(2);
        System.out.println(a.get(2));
        a.set(2,"E");
        System.out.println(a);
       
        System.out.println( a.indexOf(a));
        System.out.println( a.lastIndexOf(a));
        System.out.println("=====LinkedList======");
        
        LinkedList ll=new LinkedList();
        ll.add(30);
		ll.add(0);
		ll.add("DAURGA");
		ll.add(10);
		ll.add(5);
        ll.add(null);
        
        System.out.println(ll);
        ll.set(0,"Software");
        System.out.println(ll);
        ll.removeLast();
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);
        
        System.out.println("=====Vector=====");
        Vector v=new Vector();
        System.out.println(v.capacity());
        
        for(int j=1; j<=10; j++) {
        	v.addElement(j);
        }
        System.out.println(v.capacity());
        v.addElement("A");
        System.out.println(v.capacity());
        System.out.println(v);
        
        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
        
        System.out.println("====Stack====");
        Stack s=new Stack();
        s.push("A");
        s.push("D");
        s.push(4);
        s.push("C");
        
        System.out.println(s);
        System.out.println(s.search("A"));
        System.out.println(s.search("Z"));
        
        
       
        System.out.println(s.pop());
        
        
        System.out.println(s.peek());
        
        System.out.println(s.empty());
        
        System.out.println(s);
        
	}
}












