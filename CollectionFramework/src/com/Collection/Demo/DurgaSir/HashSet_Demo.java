package com.Collection.Demo.DurgaSir;
import java.util.*;
public class HashSet_Demo {

	public static void main(String[] args) {
		HashSet h=new HashSet();
        h.add("B");
        h.add("C");
        h.add("D");
        h.add("Z");
        h.add(null);
        h.add(10);
        
        System.out.println(h.add(""));//false
        System.out.println(h);//[null, B, C, D, Z, 10][insertion order is not preserved]
        h.remove("D");
      
        System.out.println(h);
	}

}
