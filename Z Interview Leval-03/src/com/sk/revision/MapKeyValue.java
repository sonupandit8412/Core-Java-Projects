package com.sk.revision;
import java.util.*;
import java.util.stream.Collectors;
public class MapKeyValue {

	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap<>();
		map.put(1,"a");
		map.put(4,"d");
		map.put(5, "a");
		map.put(2,"b");
		map.put(3,"c");
		
		
		map.entrySet().stream().forEach(System.out::println);
		System.out.println();
		
		map.forEach((key,value)->System.out.println(key+" : "+value));
		System.out.println();
		
		//filter
		map.entrySet().stream().filter(k->k.getKey()%2==0).forEach(System.out::println);
        System.out.println("-----");
        
        //find first
        Optional<String> o = map.entrySet().stream() .filter( e -> e.getKey() == 4) .map(Map.Entry::getValue) .findAny();                       
        System.out.println(o.get());
        System.out.println("-----");
        
        //reverse by key       
        map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())).forEach(System.out::println);
        System.out.println("-----");
       
        //value assending otder
        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
        System.out.println("-----");
        
	}       
}



