package collections;
import java.util.*;
public class TreeMapDemo {

	public static void main(String[] args) {
		TreeMap<String,Integer> t=new TreeMap<>(new MyComprator());
        t.put("xxx",10);
        t.put("yyy",20);
        t.put("zzz",30);
        t.put("lll", 40);
        System.out.println(t);
        System.out.println();
        t.entrySet().stream().forEach(System.out::println);
        
        System.out.println("========================");
        
        TreeMap<Integer,String> m=new TreeMap<>(new Mycomprator1());
        m.put(100,"zzz");
        m.put(103,"yyy");
        m.put(101,"xxx");
        m.put(104,"106");
      //m.put("fff","fff");
        System.out.println(m);
        Set s=m.keySet();
        System.out.println(s);
        Collection c=m.values();
        System.out.println(c);
        System.out.println();
        
        m.entrySet().stream().forEach(System.out::println);
	}

}
