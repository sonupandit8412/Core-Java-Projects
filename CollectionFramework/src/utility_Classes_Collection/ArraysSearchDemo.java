package utility_Classes_Collection;
import java.util.*;
public class ArraysSearchDemo {

	public static void main(String[] args) {
		int []a= {10,5,20,11,6};
		Arrays.sort(a);//[5,6,10,11,20]
        System.out.println(Arrays.binarySearch(a,6));
        System.out.println(Arrays.binarySearch(a,14));
        
        
        String[] s= {"A","Z","B"};
        Arrays.sort(s);//[A,B,Z]
        System.out.println(Arrays.binarySearch(s,"Z"));
        System.out.println(Arrays.binarySearch(s, "S"));
        
        Arrays.sort(s,new MyComprator4());
        System.out.println(Arrays.binarySearch(s,"Z",new MyComprator4()));
        System.out.println(Arrays.binarySearch(s,"S",new MyComprator4()));
	    System.out.println();
	
	}

}















