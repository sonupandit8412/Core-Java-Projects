package com.file.test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Date;
import java.util.Random;

public class FieTest {
	
	public static void main(String[] args) throws Exception {
		
		  //Creating a File object for directory
	      File directoryPath = new File("D:\\ADR\\");
	      //List of all files and directories
	      File filesList[] = directoryPath.listFiles();
	      System.out.println("List of files and directories in the specified directory:");
	      for(File file : filesList) {
	    	  if(file.toString().endsWith(".txt")) {
	         System.out.println("File name: "+file.getName());
	         System.out.println("File path: "+file.getAbsolutePath());
	         System.out.println("Size :"+file.getTotalSpace());
	         System.out.println(" ");
	         
	        
	            String filePath = "D:\\ADR\\text.txt";
//	            String filePath = "C:\\Users\\10141S4P\\Downloads\\new.pdf";
//	            ByteArrayOutputStream out = convertDocToByteArray(file.getAbsolutePath());
//	            System.out.print("File Input: "+out.toString());
//	            byte[] decoded= Base64.getDecoder().decode(out.toString());
    
//	            convertByteTopdf(decoded);
	        
	         
	         
	         
	         
	         
	    	  }
	    	  }
	      }
	      
	      public static void convertByteTopdf( byte[] bytes ) throws FileNotFoundException, IOException {
	          //byte[] bytes = bos.toByteArray();


	          File tempfile = new File("D:\\ADR\\pdf"+new Random(1000)+".pdf");
	          FileOutputStream fos = new FileOutputStream(tempfile);
	          System.out.println("\nFile out: "+fos);
	          fos.write(bytes);
	          fos.flush();
	          fos.close();
	      }
	     
	       public static ByteArrayOutputStream convertDocToByteArray(String sourcePath) throws FileNotFoundException, IOException {


	          File file = new File(sourcePath);
	         
	          FileInputStream fis = new FileInputStream(file);
	         
	          ByteArrayOutputStream bos = new ByteArrayOutputStream();
	          byte[] buf = new byte[1024];
	          try {
	              for (int readNum; (readNum = fis.read(buf)) != -1;) {
	                  bos.write(buf, 0, readNum);
	         
	              }
	          } catch (IOException ex) {
	              System.out.println("Exception: "+ex.getMessage());
	          }
	          System.out.println(bos.toString());
	          return bos;
	      }

	
	
	
}
