package test;

import java.util.ArrayList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		String s="My name is Sonu kumar";
		
		
		System.out.println(s.substring(16,21)+" "+s.substring(11,16)+" "+s.substring(8,10)+" "+s.substring(3,7)+" "+s.substring(0,2));
		
		List<String> l=new ArrayList<>();
		l.add("sonu");
		l.add("raj");
		l.add("rohit");
		l.add("suresh");
		l.add("avi");
		l.add("sonu");
		System.out.println(l);
		
		l.stream().distinct().sorted().forEach(System.out::println);
		
	    
	    
	    
        
	}   

}
