package generics_in_Collection;

import java.util.ArrayList;

public class Gen_Method {
	
	public void m1(ArrayList<String>l) {
		
	}
	/*
	 * public void m1(ArrayList<Integer>l) {
	 * 
	 * }
	 */
 
	public static void main(String[] args) {
		ArrayList l1=new ArrayList<String>();
		l1.add(10);
		l1.add(10.5);
		l1.add(null);
		System.out.println(l1);
		
		ArrayList<String> l2=new ArrayList<String>();
		l2.add("A");
		l2.add("B");
		l2.add(null);
		System.out.println(l2);

	}

}
