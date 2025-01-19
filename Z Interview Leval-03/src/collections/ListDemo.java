package collections;
import java.util.*;
public class ListDemo {

	public static void main(String[] args) {
		System.out.println("=========ArrayList==========");
		List l=new ArrayList();
		l.add("aarti");
		l.add("sonu");
		l.add("pooja");
		l.add(10);
		l.add(null);
		l.add(30);
		l.add("sonu");
		System.out.println(l);
		l.addAll(l);
		System.out.println(l);
		l.remove(null);
		System.out.println(l);
		l.retainAll(l);
		System.out.println(l);
		System.out.println(l.retainAll(l));
		System.out.println(l.contains("sonu"));
		System.out.println(l.contains(10)+"  "+l.contains(null)+"  "+l.contains("dog"));
		System.out.println(l.remove("sonu"));
		l.remove("sonu");
		System.out.println(l);
		l.add(3,"janu");
		System.out.println(l);
		l.set(0, 1);
		System.out.println(l);
		System.out.println(l.get(3)+"   "+l.get(5));
		System.out.println(l.isEmpty());
		System.out.println(l.size());
		
		System.out.println("\n=========LinkedList==========");
		LinkedList l1=new LinkedList();
		l1.add("gopi");
		l1.addFirst("xxx");
		System.out.println(l1);
		l1.addLast(500);
		System.out.println(l1);
		System.out.println(l1.getLast());
		System.out.println(l1.getFirst());
		l1.removeFirst();
		System.out.println(l1);
		l1.removeLast();
		System.out.println(l1);
		l1.clear();
		System.out.println(l1);
		
		System.out.println("\n=========Vector==========");
		Vector v=new Vector();
		v.addElement("sonu");
		v.addElement(100);
		v.addElement(null);
		v.addElement("sonu");
		System.out.println(v);
		System.out.println(v.elementAt(1));
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		System.out.println(v.indexOf(null));
		System.out.println(v.size());
		System.out.println(v.capacity());
		v.removeElement(100);
		System.out.println(v);
		v.removeElementAt(1);
		System.out.println(v);
		boolean e=l.equals(v);
		System.out.println(e);
		v.removeAllElements();
		System.out.println(v);
		
		System.out.println("\n=========Stack==========");
		Stack s=new Stack();
		s.push("Joy");
		s.push(100);
		s.push("raj");
		s.push("mannu");
		s.push("raj");
		s.push(null);
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s.search("mannu"));
		System.out.println(s.empty());
		System.out.println(s);
		
		
		System.out.println("\n==========Iterator===========");
		ArrayList al=new ArrayList();
		for(int i=0; i<=10; i++) {
			al.add(i);
		}
		System.out.println(al);
	
	Iterator itr=al.iterator();
	while(itr.hasNext()) {
		Integer I=(Integer)itr.next();
		if(I%2==0)
			System.out.println(I);
		else
			itr.remove();
		
	}
	       System.out.println(al);
	}
}
