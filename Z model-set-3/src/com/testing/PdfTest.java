package com.testing;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class PdfTest {
    public static void main(String[] args) throws Exception {
    	 //Creating a File object for directory
        File directoryPath = new File("D:\\ADR\\");
        //List of all files and directories
        File filesList[] = directoryPath.listFiles();
         System.out.println("List of files and directories in the specified directory:");
        Scanner sc = null;
        StringBuffer sb = new StringBuffer();
        for(File file : filesList) {
           System.out.println("File name: "+file.getName());
           System.out.println("File path: "+file.getAbsolutePath());
           System.out.println("Size :"+file.getTotalSpace());
           //Instantiating the Scanner class
           sc= new Scanner(file);
           String input;
           while (sc.hasNextLine()) {
              input = sc.nextLine();
              sb.append(input+" ");
           }
           System.out.println("Contents of the file: "+sb.toString());
           System.out.println(" ");        
             //Instantiating the FileOutputStream class
//           FileOutputStream fileOut = new FileOutputStream("C:\\Users\\home\\Downloads\\json-simple-1.1.jar\\"+file.getName().replace(".txt", ".pdf").toString());
//           //Instantiating the DataOutputStream class
//           DataOutputStream outputStream = new DataOutputStream(fileOut);
//           //Writing UTF data to the output stream
//           outputStream.write(sb.toString().getBytes());
//           outputStream.flush();
           
           
           
           
           System.out.println("Data entered into the file");
        }
        
           
    }
    public static void convertByteTopdf( byte[] bytes ) throws FileNotFoundException, IOException {
        //byte[] bytes = bos.toByteArray();
    	
    	
    	 File directoryPath = new File("D:\\ADR\\");
         //List of all files and directories
         File filesList[] = directoryPath.listFiles();
          System.out.println("List of files and directories in the specified directory:");
         Scanner sc = null;
         StringBuffer sb = new StringBuffer();
         for(File file : filesList) {
//            System.out.println("File name: "+file.getName());
//            System.out.println("File path: "+file.getAbsolutePath());
//            System.out.println("Size :"+file.getTotalSpace());
            //Instantiating the Scanner class
            sc= new Scanner(file);
            String input;
            while (sc.hasNextLine()) {
               input = sc.nextLine();
            //   sb.append(input+" ");
            }
    	
    	
    	


        File tempfile = new File("C:\\Users\\home\\Downloads\\json-simple-1.1.jar\\"+file.getName().replace(".txt", ".pdf").toString());
        FileOutputStream fos = new FileOutputStream(tempfile);
        System.out.println("\nFile out: "+fos);
        fos.write(bytes);
        fos.flush();
        fos.close();
    }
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
