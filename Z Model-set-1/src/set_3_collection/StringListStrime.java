package set_3_collection;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StringListStrime {

	public static void main(String[] args) {
		
		List<String> list=Arrays.asList("Java","Scale","C++","Hashkell","Lips","JavaScript","Technonlogy");
		
		for(String s:list) {
			System.out.println(s);
		}

		list.stream().forEach(System.out::println);
		System.out.println("----------------------------------");
		
		//start with j & L
		List<String> start=list.stream().filter(t->t.toLowerCase().startsWith("j") || t.toLowerCase().startsWith("c")).toList();
		System.out.println("Start with j & c : "+start);
		
		//end with e
		List<String> end=list.stream().filter(k->k.toLowerCase().endsWith("e")).toList();
		System.out.println(end);
		
		//sorted name
		List<String> sort=list.stream().sorted().toList();
		System.out.println(sort);
		
		//reverse name
		List<String> reverse=list.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println("Reverse name : "+reverse);
		
		//print length >4
		List<String> length=list.stream().filter(t->t.length()>4).toList();
		System.out.println("Length >4 : "+length);
		
	}

}














