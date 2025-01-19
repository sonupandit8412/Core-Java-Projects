package com.Collection.Demo.DurgaSir;

import java.util.Comparator;

public class MyComprator1 implements Comparator {

	@Override
	public int compare(Object obj1, Object obj2) {
		String s1=obj1.toString();
		String s2=(String)obj2;
		return s2.compareTo(s1);//[Sobharani, Roja, Ramulamma, RajKumari, GanghaBhawani]

		//return s1.compareTo(s2);//[GanghaBhawani, RajKumari, Ramulamma, Roja, Sobharani]

	}

}
