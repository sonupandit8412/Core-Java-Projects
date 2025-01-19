package set_3_collection;

import java.util.TreeMap;

public class TreeMapComprator {

	public static void main(String[] args) {
		TreeMap<String,Integer> t=new TreeMap<>(new MyComprator());
		//sorting to key
		t.put("xxx", 10);
		t.put("yyy", 20);
		t.put("zzz", 30);
		t.put("zzz", 10);
	//	t.put(null, 30); 
		t.put("lll", 40);
		
		System.out.println(t);
		System.out.println();
		t.entrySet().stream().forEach(System.out::println);
		
		System.out.println("\n=======================");
        TreeMap<Integer,String> m=new TreeMap<>(new MyComrator1());
        m.put(100, "zzz");
        m.put(105, "yyy");
        m.put(104, "xxx");
//      m.put(null, null);
        System.out.println(m);
        System.out.println();
        m.entrySet().stream().forEach(System.out::println);
        
	}

}





















