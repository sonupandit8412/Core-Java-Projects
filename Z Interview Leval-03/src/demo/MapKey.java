package demo;

import java.util.*;
import java.util.Map.Entry;

public class MapKey {

	public static void main(String[] args) {
		Map<Integer,String> map=new LinkedHashMap<>();
		map.put(1,"sonu");
		map.put(5,"raja");
		map.put(6,"pooja");
		map.put(2,"roy");
		map.put(3,"avisekh");
		map.put(1,"rama");
		
		System.out.println(map);
		
		map.entrySet().stream().forEach(System.out::println);
		System.out.println("----------");
		map.forEach((key,value)->System.out.println(key+" : "+value));
		System.out.println("----------");
		map.entrySet().stream().filter(k->k.getKey()%2==0).forEach(System.out::println);

		System.out.println("----------");
		map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
		System.out.println("----------");
		map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
		
		System.out.println("----------");
        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);
		
		System.out.println("----------");
		Optional<String> map1=map.entrySet().stream().filter(e->e.getKey()==5).map(Map.Entry::getValue).findAny();
		System.out.println(map1.get());
		
		
	}

}
