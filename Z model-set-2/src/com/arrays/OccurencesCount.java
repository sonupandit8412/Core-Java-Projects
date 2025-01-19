package com.arrays;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class OccurencesCount {

	public static void main(String[] args) {
		
		String str="My Name Is Sonu Kumar Pandit";
		
		str=str.toLowerCase();
		
		Map<String,Long> result=Arrays.stream(str.split("")).collect(Collectors.groupingBy(s->s,
				      LinkedHashMap::new,Collectors.counting()));
		                            
		System.out.println(result);
        
	}
}