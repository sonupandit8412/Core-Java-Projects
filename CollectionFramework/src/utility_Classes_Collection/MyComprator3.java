package utility_Classes_Collection;

import java.util.Comparator;

public class MyComprator3 implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		String st1=o1.toString();
		String st2=o2.toString();
		
		
		return st1.compareTo(st2);
	}

}
