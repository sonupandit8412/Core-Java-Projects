package com.nit.array;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class OccurencesString{

	public static void main(String[] args) {
		
		String st="Java is a Programming Language";
		st=st.toLowerCase();
		
		Map<String,Long> list=Arrays.stream(st.split(" ")).
				collect(Collectors.groupingBy(s->s,LinkedHashMap::new, Collectors.counting()));
        
		System.out.println(list);
		
		String s="hello kapil";

		int wordLength=s.split("\\s").length;

		System.out.println("\n"+wordLength);
		
	}
}
