package com.sk.revision;

import java.nio.file.DirectoryStream.Filter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringList {

	public static void main(String[] args) {
		List<String> list=Arrays.asList("Java","Scale","C++","Haskell","Lips","JavaScript","Teachnologye");
        
		for(String s:list) {
			System.out.println(s);
		}
		System.out.println("\n");
		list.stream().forEach(System.out::println);
		//start with j & L:
		List<String> start=list.stream().filter(t->t.toLowerCase(). startsWith("j") || t.toLowerCase().startsWith("l")).collect(Collectors.toList());
		System.out.println("String start with j & L:-> "+start);
		
		//end with e
		List<String> end=list.stream().filter(t->t.endsWith("e")).collect(Collectors.toList());
		System.out.println("\nString end with:-> "+end);
		
		//sorted name
		List<String> sort=list.stream().sorted().collect(Collectors.toList());
		System.out.println("\nSorted name: "+sort);
		
		//reverse name
		List<String> reverse=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("\nReverse order: "+reverse);
		
		//print length>4
		List<String> length=list.stream().filter(t->t.length()>4).collect(Collectors.toList());
		System.out.println("\nlength: "+length);
		
		
	}

}
