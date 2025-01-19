package collections;
import java.util.*;
public class BinarySearchDemo {

	public static void main(String[] args) {
		List<String>  l=new ArrayList<>();
		l.add("Z");
		l.add("A");
		l.add("M");
		l.add("K");
		l.add("a");
		System.out.println(l);
		Collections.sort(l);
		System.out.println(l);
		System.out.println(Collections.binarySearch(l,"Z"));
		System.out.println(Collections.binarySearch(l,"J"));

		System.out.println("===========================");
		List<Integer> list=new ArrayList<>();
		list.add(15);
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(5);
		System.out.println(list);
		Collections.sort(list);;
		System.out.println(list);
		System.out.println(Collections.binarySearch(list, 10));
		System.out.println(Collections.binarySearch(list,15));
		System.out.println(Collections.binarySearch(list,13));
	}

}
