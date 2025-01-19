package com.sk.revision;
import java.security.Identity;
import java.util.*;
public class ListAvrage {

	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(3,7,8,1,5,9);
		
		double sum=0;
		for(double no:number) {
			sum=sum+no;
		}
        System.out.println("Sum: "+sum);
	
        List<Integer> prime=Arrays.asList(2,3,5,7,11,13,17,19,23,29);
        IntSummaryStatistics stats=prime.stream().mapToInt(x->x).summaryStatistics();
        System.out.println("Highest Prime number: "+stats.getMax());
        System.out.println("Lowest Prime number: "+stats.getMin());
        System.out.println("Sum of all: "+stats.getSum());
        System.out.println("Average of all prime number: "+stats.getAverage());     
}
}