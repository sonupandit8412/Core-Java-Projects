package com.nit.array;
import java.util.Scanner;
public class Demo3 {

	public static void main(String[] args) {
		int[]sub=new int[5];//subject marks
		int total=0;//obtained marks
		float per;//percentage
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter marks for 5 subjects:");
		for(int i=0; i<5; i++) {
			System.out.print("Enter marks for subjects ["+(i+1)+"]:");
			sub[i]=s.nextInt();
		}
		for(int i=0; i<5; i++) {
			total=total+sub[i];
		}
		per=(float)total/5;
		System.out.println("percentage:"+per);
	}
}











