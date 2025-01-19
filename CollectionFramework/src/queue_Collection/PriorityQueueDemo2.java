package queue_Collection;

import java.util.*;
//import java.lang.*;
public class PriorityQueueDemo2 {

	public static void main(String[] args) {
		PriorityQueue q=new PriorityQueue(15,new MyComprator());
		q.offer("A");
		q.offer("Z");
		q.offer("L");
		q.offer("B");
		
		System.out.println(q);
		
	}
}
