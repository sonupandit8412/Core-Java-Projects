package com.collection;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MapStreamKeyVal {

	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap<>();
		//hashmap- key sorting order
		map.put(1, "a");
		map.put(4, "d");
		map.put(5, "a");
		map.put(2, "b");
		map.put(3, "c");
		
		System.out.println(map);
		map.entrySet().stream().forEach(System.out::println);
		System.out.println();
		
		map.forEach((k,v)->System.out.println(k+" : "+v));
		System.out.println();
		
		//filter
		map.entrySet().stream().filter(k->k.getKey()%2==0).forEach(System.out::println);
		System.out.println();
		
		//find first
		Optional<String> o=map.entrySet().stream().filter(e->e.getKey()==4).map(Map.Entry::getValue).findAny();
		System.out.println(o.get());
		System.out.println();
		
		//reverse by key
		map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())).forEach(System.out::println);
		System.out.println();
		
		//value assending order
		map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
		System.out.println();
	}
}
