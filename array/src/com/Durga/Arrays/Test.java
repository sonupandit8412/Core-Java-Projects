package com.Durga.Arrays;

public class Test {

	public static void main(String[] args) {
		Sum(new int[] {10,20,30});//Anonymous array

	}
    public static void Sum(int[]x) {
    	int total=0;
    	for(int x1:x) {
    		total=total+x1;
    	}
    	System.out.println("The sum: "+total);
    }
}
