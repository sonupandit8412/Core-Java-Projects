package string;

import java.util.Scanner;

public class NotAllow {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String Value");
		String st=sc.nextLine();
		
		if(st.length()<=25) {
			System.out.println(st);
		}
		else {
			System.out.println("Plese Enter Value <=25 charector");
		}

	}

}
