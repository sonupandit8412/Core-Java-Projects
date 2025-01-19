package com.nit.details.com;
import p1.BookData;

import java.util.Scanner;
public class BookDataFull {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
        System.out.println("======Book Details=====");
        System.out.println("BOOK CODE");
        String bCode=s.nextLine();
        System.out.println("BOOK NAME");
        String bName=s.nextLine();
        System.out.println("BOOK AUTHOR");
        String bAuthor=s.nextLine();
        
        BookData bd=new BookData(bCode,bName,bAuthor);
        bd.getBookData();
        
        
	}

}
