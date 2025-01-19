package mcq;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class TryWithResources {

	public static void main(String[] args) {
		try(FileOutputStream fos=new FileOutputStream("abc.txt")){
			String msg="Welcome to java Tpoint";
			byte []byteArray=msg.getBytes();  //convert string into byte array
		    fos.write(byteArray);
		    
		    System.out.println("Massage Written to file sucessfully");
		} catch (Exception e) {
		    System.out.println(e);
			
		}
	}

}
