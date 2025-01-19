package collections;

import java.util.*;

public class MapLatest {

	public static void main(String[] args) {
		System.out.println("========HashMap=========");
		HashMap m1=new HashMap();
		m1.put("sonu", 700);
		m1.put("daymond", 800);
		m1.put("sonu", 600);
		m1.put("vinktesh",200);
		m1.put(null, null);
		m1.put("nagraj", 500);
		System.out.println(m1);
		System.out.println(m1.put("sonu",1000));
		System.out.println(m1);
		Set s=m1.keySet();
		System.out.println(s);
		Collection c=m1.values();
        System.out.println(c);
        m1.forEach((k,v)->System.out.println(k+" : "+v));
        System.out.println(m1.remove("sonu"));
        System.out.println(m1);
        System.out.println(m1.get("nagraj"));
        System.out.println(m1.size());
        
        System.out.println("=======LinkedHashMap======");
        LinkedHashMap m2=new LinkedHashMap();
		m2.put("sonu", 700);
		m2.put("daymond", 800);
		m2.put("sonu", 600);
		m2.put("vinktesh",200);
		m2.put(null, null);
		m2.put("nagraj", 500);
		System.out.println(m2);
		Set s2=m2.keySet();
		System.out.println(s2);
		Collection c2=m1.values();
        System.out.println(c2);
        m2.forEach((k,v)->System.out.println(k+" : "+v));
        System.out.println(m2.remove("sonu"));
        System.out.println(m2);
        System.out.println(m2.get("nagraj"));
        System.out.println(m2.size());
        System.out.println(m2);
        
        System.out.println("=======HashTable======");
        Hashtable m3=new Hashtable();
		m3.put("sonu", 700);
		m3.put("daymond", 800);
		m3.put("sonu", 600);
		m3.put("vinktesh",200);
		//m3.put(null, null);
		m3.put("nagraj", 500);
		System.out.println(m3);
		Set s3=m3.keySet();
		System.out.println(s3);
		Collection c3=m1.values();
        System.out.println(c3);
        m3.forEach((k,v)->System.out.println(k+" : "+v));
        System.out.println(m3.remove("sonu"));
        System.out.println(m3);
        System.out.println(m3.get("nagraj"));
        System.out.println(m3.size());
        System.out.println(m3);
        
//        {null=null, daymond=800, sonu=600, nagraj=500, vinktesh=200}
//        {sonu=600, daymond=800, vinktesh=200, null=null, nagraj=500}
//        {nagraj=500, vinktesh=200, sonu=600, daymond=800}
	}
}
