package set_3_collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Set;

public class MapCollectionAll {

	public static void main(String[] args) {
		
		System.out.println("\n=========HashMap=========");
		HashMap m1=new HashMap();
		//duplicate not allow,not presurver
		m1.put("sonu",700);
		m1.put("dymond", 800);
		m1.put("sonu",600);
		m1.put("vinaktesh",200);
		m1.put(null,526);
		m1.put("nagraj", null);
		m1.put(null, null);
        System.out.println(m1);
        System.out.println(m1.put("sonu", 1000));
        System.out.println(m1);
        Set s=m1.keySet();
        System.out.println(s);
        m1.forEach((k,v)->System.out.println(k+" : "+v));
        m1.remove("sonu");
        System.out.println(m1);
        System.out.println(m1.get("nagraj"));
        System.out.println(m1.size());
        
        System.out.println("\n===========LinkedHashMap========");
        LinkedHashMap m2=new LinkedHashMap();
        m2.put("sonu",700);
		m2.put("dymond", 800);
		m2.put("sonu",600);
		m2.put("vinaktesh",200);
		m2.put(null,526);
		m2.put("nagraj", null);
		m2.put(null,null);
		
		System.out.println(m2);
		Set s2=m2.keySet();
		System.out.println(s2);
		Collection c2=m1.values();
		System.out.println(c2);
		m2.forEach((k,v)->System.out.println(k+" : "+v));
		m2.remove("sonu");
		System.out.println(m2);
		System.out.println(m2.get("nagraj"));
		System.out.println(m2.size());
		System.out.println(m2);
        
		System.out.println("\n==========HashTable==========");
		Hashtable m3=new Hashtable();
		//null and duplicate key not allow
		 m3.put("sonu",700);
	     m3.put("dymond", 800);
		 m3.put("sonu",600);
		 m3.put("vinaktesh",200);
//		 m3.put(null,526);
//		 m3.put("nagraj", null);
//		 m3.put(null,null);
		 
		 System.out.println(m3);
		 Set s3=m3.keySet();
		 System.out.println(s3);
		 Collection c3=m3.values();
		 System.out.println(c3);
		 m3.forEach((k,v)->System.out.println(k+" : "+v));
		 m3.remove("sonu");
		 System.out.println(m3);
		 System.out.println(m3.get("nagraj"));
		 System.out.println(m3.size());
		 System.out.println(m3);
	}
}













