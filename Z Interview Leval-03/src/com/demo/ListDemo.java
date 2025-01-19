package com.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ListDemo {
    int sum=0;
	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        l.add(50);
        
        System.out.println(l);
        
        List<Integer> l1=l.stream().map(t->t).collect(Collectors.toList());
        System.out.println(l1);
        
	}

}
