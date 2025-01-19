package file;
import java.io.*;
public class Test2 {

	public static void main(String[] args) {
		int count=0;
		File f=new File("C:\\\\Sonu\\\\java\\\\eclipse-workspace\\\\File I_O");
	    String[] s=f.list();
	    for(String s1:s) {
	    	File f1=new File(f,s1);
	    	if(f1.isFile()) {
	    		count ++;
	    		System.out.println(s1);
	    	}
	    }
	    System.out.println("The total Number of file: "+count);
	}

}
