package p2;

import java.util.Scanner;
import p1.Book;
public class BookDt {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the book code");
		String bc=s.nextLine();
		System.out.println("Enter the bName");
		String bn=s.nextLine();
		System.out.println("Enter the bAuthor");
		String ba=s.nextLine();
		System.out.println("Enter the bNo");
		int bn1=s.nextInt();

		Book bd=new Book(bc,bn,ba,bn1);
		bd.getBook();
	}

}
