package properties_map_collection;
import java.io.*;
import java.util.*;
public class PropertiesDemo {

	public static void main(String[] args)throws Exception {
		Properties p=new Properties();
		FileInputStream fis=new FileInputStream("abc.Properties");
        p.load(fis);
        System.out.println(p);
        String s=p.getProperty("venky");
        System.out.println(s);
        p.setProperty("Nag", "888858");
        
        FileOutputStream fos=new FileOutputStream("abc.Properties");
        p.store(fos,"Update by durga for SCJP");
	}
}
