package file;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilterReader;
import java.io.IOException;
import java.io.IOException;
import java.io.*;
public class FileWritterDemo {

	public static void main(String[] args) throws IOException {
		
        ////////////////////////////////////////////////
        File f1=new File("abc.txt");
        char[] ch=new char[(int)f1.length()];
        FileReader fr=new FileReader(f1);
        fr.read(ch);
        for(char ch2:ch){
        	System.out.println(ch2);
        }
        
         
	}

}
