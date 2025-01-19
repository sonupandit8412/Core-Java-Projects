package com.Collection.Demo.DurgaSir;
import java.util.*;
public class TreeSet_StBuff {
      public static void main(String[]args) {
    	  TreeSet t=new TreeSet(new MyComprator2());
    	  t.add(new StringBuffer("A"));
    	  t.add(new StringBuffer("Z"));
    	  t.add(new StringBuffer("K"));
    	  t.add(new StringBuffer("L"));
    	  System.out.println(t);//[A,K,L,Z]
      }
}
