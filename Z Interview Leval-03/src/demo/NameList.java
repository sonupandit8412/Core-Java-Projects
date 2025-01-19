package demo;

import java.util.*;
import java.util.stream.Collectors;

public class NameList {

	public static void main(String[] args) {
		List<String> l=new ArrayList<>();
		l.add("sonu");
		l.add("Raj");
		l.add("monu");
		l.add("pankaJ");
		l.add("jony");
		l.add("Raj");
		l.add("avi");
		l.add("monu");
		System.out.println("Print       :     "+l);
		List<String> lt=l.stream().map(t->t).collect(Collectors.toList());
		System.out.println("Print       :     "+lt);
		//l.stream().forEach(System.out::println);
		
		List<String> list=l.stream().sorted().collect(Collectors.toList());
		System.out.println("Sorted      :     "+list);
		
		List<String> list2=l.stream().distinct().collect(Collectors.toList());
		System.out.println("Duplicate Remove: "+list2);
		
		List<String> list3=l.stream().filter(k->k.startsWith("s") || k.startsWith("r") || k.toLowerCase() .endsWith("j")).collect(Collectors.toList());
		System.out.println("startWith    :    "+list3);

		List<String> list4=l.stream().map(k->k.replace("sonu", "sony") ).collect(Collectors.toList());
		System.out.println("Replace      :    "+list4);
		
		List<String> list5=l.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("Reverse Order   : "+list5);
		
		List<String> list6=l.stream().filter(k->k.length()==3 || k.length()>3 && k.length()<5).collect(Collectors.toList());
		System.out.println("Length>4        : "+list6);
		
	    List<String> list7=l.stream().limit(7).skip(5).toList();
	    System.out.println("Size of list    : "+l.size());
	    System.out.println("Skip            : "+list7);
		
	    
	    
		Collections.reverse(l);
		System.out.println("Reverse         : "+l);
		
		List<String> al=Arrays.asList("dog","cat","elephent","fox","lion","cow");
		System.out.print("Print second list:[");
		for(String s:al) {
			System.out.print(s+",");
		}
		System.out.println("]");
	}

}
