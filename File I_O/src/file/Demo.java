package file;
import java.io.*;
public class Demo {

	public static void main(String[]args)throws IOException {
		File f1=new File("abc.txt");
		System.out.println(f1);
		System.out.println(f1.exists());
		f1.createNewFile();
		System.out.println(f1.exists());
		
		System.out.println("-----------");
		
		File f2=new File("durga...123");
		System.out.println(f2.exists());//
		f2.createNewFile();
		System.out.println(f2.exists());
		
		System.out.println("-----------");
		
		File f3=new File("durga123");
		System.out.println(f3.exists());
		f3.mkdir();
		System.out.println(f3.exists());
		
		System.out.println("-----------");
		
		
	}
}






























