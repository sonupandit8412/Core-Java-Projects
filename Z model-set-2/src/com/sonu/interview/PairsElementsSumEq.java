package com.sonu.interview;

public class PairsElementsSumEq{
	
	
    static void validPairs(int inputArray[], int inputNumber){
        System.out.println("Element's pair whose sum is "+inputNumber+" are : ");
 
        for (int i = 0; i < inputArray.length; i++){
            for (int j = i+1; j < inputArray.length; j++){
                if(inputArray[i]+inputArray[j] == inputNumber){
                    System.out.println(inputArray[i]+" + "+inputArray[j]+" = "+inputNumber);
                }
            }
        }
    }
 
    public static void main(String[] args){
    	
    	validPairs(new int[] {5, 6, 5, -10, 8, 5, 20}, 11);
    	validPairs(new int[] {3, -5, 9, 11, 25, 13, 12, 8}, 20);
    	validPairs(new int[] {9, 13, 40, 15, 16, 10, -15}, 25);
    	validPairs(new int[] {10, 23, 125, 41, -75, 40, 27, 11}, 50);
    }
}
/* OUTPUT:-

Element's pair whose sum is 11 are : 
5 + 6 = 11
6 + 5 = 11
6 + 5 = 11
Element's pair whose sum is 20 are : 
-5 + 25 = 20
9 + 11 = 20
12 + 8 = 20
Element's pair whose sum is 25 are : 
9 + 16 = 25
40 + -15 = 25
15 + 10 = 25
Element's pair whose sum is 50 are : 
10 + 40 = 50
23 + 27 = 50
125 + -75 = 50

*/