package com.nit.details.com;
import java.util.Scanner;
public class DetailsShortEmp {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
        System.out.println("Enter the user name");
        String userName=s.nextLine();
        System.out.println("Enter the mail ID");
        String mId=s.nextLine();
        System.out.println("Enter the phone number");
        long phon=s.nextLong();
        
        
        System.out.println("======User details======");
        System.out.println("userName: "+userName);
        System.out.println("mailId  : "+mId);
        System.out.println("PhNumber: "+phon);
	}

}
 