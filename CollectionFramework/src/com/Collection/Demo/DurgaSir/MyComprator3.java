package com.Collection.Demo.DurgaSir;

import java.util.Comparator;

public class MyComprator3 implements Comparator {

	@Override
	public int compare(Object obj1, Object obj2) {
			String s1=obj1.toString();
			String s2=obj2.toString();
			int l1=s1.length();
			int l2=s2.length();
		//return s1.compareTo(s2);//[A,AA,ABC,ABCD,XX]
		//return s2.compareTo(s1);//[XX,ABCD,ABC,AA,A]
		//return s2.compareTo(s2);//[A]
			
			if(l1<l2)
				return -1;
			
			else if(l1>l2)
				return 1;
			
			else
				return s1.compareTo(s2);
	}

}
