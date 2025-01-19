package collections;

import java.util.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

public class SetDemo {

	public static void main(String[] args) {
		System.out.println("========HashSet=========");
		HashSet s=new HashSet();
        s.add("A");
        s.add("f");
        s.add("B");
        s.add("C");
        s.add(null);
        s.add("B");
        s.add(10);
        s.add(null);
        System.out.println(s);//[null, A, B, C, f, 10]
        
        System.out.println("=======LinkedHashSet======");
        LinkedHashSet l=new LinkedHashSet();
        l.add("A");
        l.add("f");
        l.add("B");
        l.add("C");
        l.add(null);
        l.add("B");
        l.add(10);
        l.add(null);
        System.out.println(l);
        
        System.out.println("=======TreeSet======");
        //only homogenious data is allow
        TreeSet t=new TreeSet();
        t.add("A");
        t.add("f");
        t.add("B");
        t.add("C");
        //t.add(null);       
        System.out.println(t);
        
       System.out.println("=======PriorityQueu======");
       //object should Be homogenious,null not allow
       PriorityQueue pq=new PriorityQueue();
       //pq.offer(null);
       pq.offer("s");
       pq.offer("A");
       pq.offer("k");
       pq.offer("10");
       pq.offer("w");
       pq.offer("s");
       pq.offer("U");
      // pq.offer(10);
       
       System.out.println(pq);;
       System.out.println("======PriorityBlockingQueu=====");
       BlockingQueue q=new PriorityBlockingQueue();
       q.add("A");
       q.add("f");
       q.add("B");
       q.add("C");
       //q.add(null);
       q.add("B");
       pq.add("s");
       pq.add("A");
      // q.add(10);
       //q.add(null);
       System.out.println(q);
	}

}



















