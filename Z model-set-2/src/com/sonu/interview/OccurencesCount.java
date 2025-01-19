package com.sonu.interview;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class OccurencesCount {

	public static void main(String[] args) {
		
		String str="My Name Is Sonu Kumar Pandit";
		
		str=str.toLowerCase();
		
		//Using Java8 Stream API
		Map<String,Long> result=Arrays.stream(str.split("")).collect(Collectors.groupingBy(s->s,
				      LinkedHashMap::new,Collectors.counting()));
		
		System.out.println(result);
        
	}
}
//output:- {m=3, y=1,  =5, n=3, a=3, e=1, i=2, s=2, o=1, u=2, k=1, r=1, p=1, d=1, t=1}