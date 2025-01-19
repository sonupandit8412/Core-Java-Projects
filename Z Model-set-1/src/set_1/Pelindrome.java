package set_1;

import java.util.Scanner;

public class Pelindrome {

	public static void main(String[] args) {
		String a,b;
		StringBuffer sb;
		
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of pelindrom");
        
        a=sc.nextLine();
        sb=new StringBuffer(a);
        b=sb.reverse().toString();
          
        if(a.equals(b)) {
        	System.out.println(a+" is pelindrome");
        }else {
			System.out.println(a+" is not pelindrome");
		}
	}

}
