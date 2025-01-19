package com.Collection.Demo.DurgaSir;
import java.util.*;
public class TreeSet_Demo_Comprator {

	public static void main(String[] args) {
		TreeSet t=new TreeSet(new MyComprator1());
		t.add("Roja");
		t.add("Sobharani");
		t.add("RajKumari");
		t.add("GanghaBhawani");
		t.add("Ramulamma");
		System.out.println(t);

	}

}
