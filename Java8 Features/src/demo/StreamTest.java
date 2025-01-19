package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamTest {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
        al.add(0);
        al.add(10);
        al.add(20);
        al.add(5);
        al.add(15);
        al.add(10);
        al.add(5);
        al.add(25);
        System.out.println(al);
        
        List<Integer> l1=al.stream().sorted().collect(Collectors.toList());
        System.out.println(l1);
        
        List<Boolean> l2=al.stream().map(i->i%2==0).collect(Collectors.toList());
        System.out.println(l2);
        
        List<Integer> l3=al.stream().filter(i->i%2==0).collect(Collectors.toList());
        System.out.println(l3);
        
        List<Integer> l4=al.stream().sorted().map(i->i*i).collect(Collectors.toList());
        System.out.println(l4);
        //Duplicate removed
        //ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 10, 1, 2, 2, 3, 3, 10, 3, 4, 5, 5));
        List<Integer> l5=al.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println("java8 to remove Duplicate: "+l5);
        
        System.out.println("Second Largest Number : "+al.get(6-2));
	}   

}
