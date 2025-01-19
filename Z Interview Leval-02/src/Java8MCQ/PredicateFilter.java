package Java8MCQ;

import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.*;
public class PredicateFilter {

	public static void main(String[] args) {
		Predicate<Integer> p=(t)->t%2==0;
		System.out.println(p.test(4));
		
		List<Integer> ls=Arrays.asList(1,2,3,4,5);
		ls.stream().filter(k->k%2==0).forEach(k->System.out.println("Print Even: "+k));
		
		List<Integer> ln=Arrays.asList(2,8,1,4,3,7,4,5,3,7,9);
		List<Integer> ln2=ln.stream().distinct().filter(f->f%2==0).collect(Collectors.toList());
		System.out.println(ln2);
        
	}
}
