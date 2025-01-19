package p2;
import java.util.Scanner;

import p1.BookData;
public class BookDataMainClass {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the bookCode");
		String bc=s.nextLine();
		
		System.out.println("Enter the bookAuthor");
		String ba=s.nextLine();
				
		System.out.println("Enter the bookName");
		String bn=s.nextLine();
		
		BookData bd=new BookData(bc,ba,bn);
		bd.getBookData();

	}

}
