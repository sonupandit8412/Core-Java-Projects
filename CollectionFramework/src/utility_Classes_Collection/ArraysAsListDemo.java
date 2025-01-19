package utility_Classes_Collection;
import java.util.*;
import java.util.Arrays;

public class ArraysAsListDemo {

	public static void main(String[] args) {
		String[] s= {"A","Z","B"};
		List l=Arrays.asList(s);
		System.out.println(l);
		s[0]="K";
		l.set(1,"L");
		
		for(String s1:s)
			System.out.println(s1);
		
		//l.add("Durga");
		//l.remove(2);
        //l.set(1,new Integer(10));
	}

}
