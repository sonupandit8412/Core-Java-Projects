package com.Collection.Demo.DurgaSir;
import java.util.*;
//import java.util.Map.Entry;
public class HashMap_Demo {

	public static void main(String[] args) {
		HashMap m=new HashMap();
        m.put("chiranjivi",700);
        m.put("balayan",800);
        m.put("vinaltesh",200);
        m.put("nagajuna",500);
        System.out.println(m);
        System.out.println(m.put("chiranjivi",1000));//700
        
        Collection c=m.values();
        System.out.println(c);
        Set s1=m.entrySet();
        Iterator itr=s1.iterator();
        
        while(itr.hasNext()) {
        	Map.Entry m1= (Map.Entry)itr.next();    
        	System.out.println(m1.getKey()+"........"+m1.getValue());
       	
        if(m1.getKey().equals("nagajuna")) {
        	m1.setValue(10000);
        }
        System.out.println(m);
	}
	}
	

}
