package com.Durga.Arrays;

public class Demo1D {

	public static void main(String[] args) {
		int[]x=new int[6];
		x[0]=10;
		x[1]=20;
		x[2]=30;
		x[3]=40;
		x[4]=50;
		x[5]=60;
		//x[6]=70;
		
		for(int i=0; i<x.length; i++) {
			System.out.print(x[i]+" ");
		}
		System.out.println("\nLength:"+x.length);
		System.out.println("Array Dimenson: "+x);
	}
}
