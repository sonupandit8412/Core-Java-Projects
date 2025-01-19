package utility_Classes_Collection;

import java.util.Arrays;

public class ArrayShortDemo {

	public static void main(String[] args) {
		int []a= {10,5,20,11,6};
		System.out.println("Primitive Array Before String");
		for(int a1:a) {
			System.out.println(a1);
		}
		
		Arrays.sort(a);
		System.out.println("Primitive Array after sorting");
		for(int a1:a) {
			System.out.println(a1);
		}
        
		String []s= {"A","Z","B"};
		System.out.println("Object Array Before String");
		for(String s1:s) {
			System.out.println(s1);
		}
		
		Arrays.sort(s);
		System.out.println("Object Arrays after sorting");
		for(String s1:s) {
			System.out.println(s1);
		}
		
		Arrays.sort(s,new MyComprator3());
		System.out.println("Object Array After Shorting By MyComprator");
	    for(String s1:s) {
	    	System.out.println(s1);
	    }
	}
}













