package file;
import java.io.*;
public class DemoTest {

	public static void main(String[] args)throws IOException {
		File f=new File("durga123");
		f.mkdir();
		System.out.println(f.exists());
		System.out.println(f.isFile());
		
		System.out.println("=====");
		File f1=new File("durga123","demo.txt");
		System.out.println(f1.exists());
		File f2=new File(f,"demo.txt");
		//f1.createNewFile();
		System.out.println(f1.exists());
		System.out.println(f2.exists());

		System.out.println("=====");
		
//		File f3=new File("e:\\xyz","abc.txt");
//		f3.createNewFile();
//		System.out.println(f3);
		
		
	} 

}
