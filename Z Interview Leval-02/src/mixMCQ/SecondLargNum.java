package mixMCQ;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondLargNum {
	public static int getSecond(Integer[]a,int total) {
		List<Integer> list=Arrays.asList(a);
		Collections.sort(list);
		System.out.println(list);
		int element=list.get(total-2);
		return element;
	}

	public static void main(String[] args) {
		Integer a[]= {1,2,3,6,5,2};
		Integer b[]= {44,66,99,77,33,22,55};
		System.out.println("Second Largest "+getSecond(a,6));
		System.out.println("Secong Largest "+getSecond(b,7));

	}

}
