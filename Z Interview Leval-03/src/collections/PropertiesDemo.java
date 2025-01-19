package collections;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesDemo {

	public static void main(String[] args) throws IOException {
		Properties p=new Properties();
		FileInputStream fis=new FileInputStream("abc.property");
		p.load(fis);
		System.out.println(fis);
		String s=p.getProperty("venky");
		System.out.println(s);
		p.getProperty("nag");
		FileOutputStream fos=new FileOutputStream("abc.property");
		p.store(fos,"updated by durga for scjp");
        
	}

}
