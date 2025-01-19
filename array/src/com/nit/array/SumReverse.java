package com.nit.array;
import java.util.Scanner;
public class SumReverse {
	
		public static void main(String[] args) 
		{   int sum=0;
			int []a=new int[10];
			Scanner s=new Scanner(System.in);
			System.out.println("Enter the value in array");

			for(int i=0; i<a.length; i++){
				a[i]=s.nextInt();
			}
			System.out.println("====Values of arrays====");
			for(int i=0; i<a.length; i++){
				System.out.println("Value of ["+i+"] is:"+a[i]);
			}
			System.out.println("\n ====reverse of array====");
			for(int i=a.length-1; i>=0; i--){
				System.out.println("Reverse Value of ["+i+"] is:"+a[i]);
				sum=a[i]+sum;
			}
		int	Average=sum/10;
		System.out.println("Sum: "+sum);
		System.out.println("Average: "+Average);
		}
	}
/*====Values of arrays====
Value of [0] is:10
Value of [1] is:20
Value of [2] is:30
Value of [3] is:40
Value of [4] is:50
Value of [5] is:60
Value of [6] is:70
Value of [7] is:80
Value of [8] is:90
Value of [9] is:100

 ====reverse of array====
Reverse Value of [9] is:100
Reverse Value of [8] is:90
Reverse Value of [7] is:80
Reverse Value of [6] is:70
Reverse Value of [5] is:60
Reverse Value of [4] is:50
Reverse Value of [3] is:40
Reverse Value of [2] is:30
Reverse Value of [1] is:20
Reverse Value of [0] is:10
Sum: 550
Average: 55

*/
	


