package Java8MCQ;

import java.util.*;

public class ForEachFilter {

	public static void main(String[] args) {
		List<String> list=new ArrayList<>();
		list.add("murrit");
		list.add("johan");
		list.add("piter");
		list.add("mark");
		list.add("mac");
		list.add("murrit");
		
		for(String s:list) {
			System.out.println(s);
		}
		System.out.println("=========");
		
		list.stream().forEach(System.out::println);
		System.out.println("=========");
		
		list.stream().sorted().forEach(System.out::println);
		System.out.println("=========");
		
		list.stream().distinct().forEach(System.out::println);
		System.out.println("=========");
		
		list.stream().filter(t->t.startsWith("m")).forEach(System.out::println);
		System.out.println("=========");
		
		Map<Integer,String> map=new HashMap<>();
		map.put(1, "a");
		map.put(2, "b");
		map.put(3, "c");
		map.put(4, "d");
		
		map.entrySet().stream().filter(k->k.getKey()%2==0).forEach(obj->System.out.println(obj));
		System.out.println("=========");
		
		map.entrySet().stream().forEach(obj->System.out.println(obj));
		System.out.println("=========");
		
		map.forEach((key,value)->System.out.println(key+" : "+value));
		
	
	}

}




















