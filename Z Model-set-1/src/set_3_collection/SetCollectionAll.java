package set_3_collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.PriorityQueue;
import java.util.TreeSet;
import java.util.concurrent.PriorityBlockingQueue;

public class SetCollectionAll {

	public static void main(String[] args) {
		System.out.println("==========HashSet=============");
		HashSet hs=new HashSet();
		hs.add("A");
		hs.add("f");
		hs.add("B");
		hs.add("C");
		hs.add(10);
		hs.add(null);
		hs.add(5);
		hs.add("A");
		System.out.println(hs);//[null, A, B, C, 5, f, 10]
        
		System.out.println("\n============LinkedHashSet==========");
		LinkedHashSet ls=new LinkedHashSet();
		ls.add("A");
		ls.add("f");
		ls.add("B");
		ls.add("C");
		ls.add(10);
		ls.add(null);
		ls.add(5);
		ls.add("A");
		System.out.println(ls);//[A, f, B, C, 10, null, 5]
		
		System.out.println("\n===========TreeSet===============");
		//only homoginious data is allow
		TreeSet t=new TreeSet();
		t.add("A");
		t.add("raja");
	//	t.add(10);
	//	t.add(null);
		t.add("G");
		t.add("A");
		System.out.println(t);//[A, G, raja]
		
		System.out.println("\n==========PriorityQueu==========");
		PriorityQueue pq=new PriorityQueue();
		//obj should be homoginus ,null not allow,inser ord not preserver
		//duplicate allow
		pq.offer("s");
		pq.offer("A");
		pq.offer("k");
//		pq.offer(10);
		pq.offer("w");
		pq.offer("U");
//		pq.offer(null);
		pq.add("A");
		pq.add("sonu");
		System.out.println(pq);//[A, U, k, w, s, sonu]
		
		System.out.println("\n==========PriorityBlockingQue=========");
		PriorityBlockingQueue q=new PriorityBlockingQueue();
		//duplicae allow ,insertion order not preserver
		q.add("A");
		q.add("f");
		q.add("B");
		q.add("C");
//		q.add(null);
		q.add("B");
		q.add("s");
		q.add("A");
//		q.add(10);
		System.out.println(q);
		
	}   

}






















