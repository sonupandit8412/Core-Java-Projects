package com.sk.revision;

import java.security.Identity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreemAPI {

	public static void main(String[] args) {
		int sum=0;
		List<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(50);
		list.add(20);
		list.add(90);
		list.add(0); 
		list.add(10);
		list.add(0); 
		
		System.out.println(list);
		//Sorting collection
		//list.stream().sorted().forEach(System.out::println);
		
		//sorted list
		List<Integer> l1=list.stream().sorted().collect(Collectors.toList());
		System.out.println("\nSorted: "+l1);
		
		//sorted reverse
		List<Integer> rev=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("\nSorted rev: "+rev);
		
		//Remove duplicatet
		List<Integer> l2=l1.stream().distinct().collect(Collectors.toList());
		System.out.println("\nDuplicate removed: "+l2);
		
		//First largest value
		
		System.out.println("\nfirst larg value: "+l2.get(5-1));
		System.out.println("\nSecond larg value: "+l2.get(5-2));
		
		//Reverse list
		Collections.reverse(list);
		System.out.println("\nreverse coll : "+list);
		
		Collections.reverse(l2);
		System.out.println("\nreverse coll: "+l2);
		
		//addition
		Optional<Integer> l3=list.stream().reduce(Integer::sum);
        System.out.println("\nSum of List: "+l3.get());
		
        //fectorial of list
        List<Integer> ft=list.stream().map(i->i*i).collect(Collectors.toList());
		System.out.println("\nFectorial: "+ft);
		
		//ComparrTo
		Integer min=list.stream().min((x,y)->x.compareTo(y)).get();
		System.out.println("\nMin: "+min);
		
		//max
		Integer max=list.stream().max((x,y)->x.compareTo(y)).get();
		System.out.println("\nMax: "+max);
		
		//filter
		List<Integer> fil=list.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println("\nFilter %2: "+fil);
		
		//Contains
		System.out.println("\nContains: "+list.contains(90));
		
		 //Sum
		Integer reduseSum=list.stream().reduce(0, (a,b)->a+b);
		System.out.println("\nreduce sum: "+reduseSum);
		
		//multiplication
		List<Integer> nl=Arrays.asList(1,5,7,4,3,1);
		Integer reduceMul=nl.stream().reduce(1, (a,b)->a*b);
		System.out.println("\nreduce Multiplication: "+reduceMul);
		
		
	}

}











