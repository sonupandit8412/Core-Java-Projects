package file;
import java.io.*;
public class Test { 

	public static void main(String[] args) {
		int count=0;
		File f=new File("C:\\Sonu\\java\\eclipse-workspace\\File I_O");
		String[] s=f.list();
		
		for(String s1:s) {
			count ++;
			System.out.println(s1);
		}
		System.out.println("Total number: "+count);

	}

}
