package Java8MCQ;

import java.util.*;

public class SortedAll {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		list.add(8);
		list.add(3);
		list.add(12);
		list.add(4);
		System.out.println(list);
		Collections.sort(list);
        System.out.println(list);
        
        Collections.reverse(list);
        System.out.println(list);
        
        list.stream().sorted().forEach(s->System.out.print(s+" "));
        System.out.println();
        list.stream().sorted(Comparator.reverseOrder()).forEach(s->System.out.println(s));
        
        
	}

}
