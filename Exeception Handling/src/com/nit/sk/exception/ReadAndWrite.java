package com.nit.sk.exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class ReadAndWrite {
	void readFile() throws FileNotFoundException {
		FileInputStream fis=new FileInputStream("d:/abc.txt");
	}
    void saveFile() throws FileNotFoundException {
    	String text="this is demo";
    	FileOutputStream fos=new FileOutputStream("d:/xyz.txt");
    	
    }
    
    public static void main(String[]args) throws FileNotFoundException {
    	ReadAndWrite rw=new ReadAndWrite();
    	rw.readFile();
    	System.out.println("hello");
    }
}
