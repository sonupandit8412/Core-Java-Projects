package com.Durga.Arrays;

public class Demo3D {

	public static void main(String[] args) {
		int[][][]x= {{{10,20,30},{40,50,60}},{{70,80},{90,100,110}}};
		/*
		 * for(int i=0; i<x.length; i++) { for(int j=0; j<x[i].length; i++) { for(int
		 * k=0; k<x[i][j].length; k++) { System.out.println(x[i][j][k]); } } }
		 */
       for(int x1[][]:x) {
    	   for(int x2[]:x1) {
    		   for(int x3:x2) {
    			   System.out.println(x3);
    		   }
    	   }
       }
       System.out.println("------------------------");
       String s="Dutrga";
       String a[][]= {{"Durga","Sonu","Tonu"},{"Joy","Tom"}};
       for(String a1[]:a) {
    	   for(String a2:a1) {
    		   System.out.println(a2);
    		   
    	   }
       }
       System.out.println("------------------------");
       System.out.println(a[0].length);
       System.out.println(s.length());
	}

}
