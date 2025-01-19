package com.nit.logical;

import java.util.Scanner;

public class NotAllowMore {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        String str=sc.nextLine();
        
        if(str.length()<=25) {
	        System.out.println("Welcome");
        }
        else {
	        System.out.println("more then 25 char not allow");
        }
   
	}

}
