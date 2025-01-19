package mix;
import java.util.*;
public class Pelindrom {

	public static void main(String[] args) {
		String a,b;
		StringBuffer sb;
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter the to chcek if it is a pelindrom");
        
        a=sc.nextLine();
        sb=new StringBuffer(a);
        b=sb.reverse().toString();
        
        if(a.equals(b)) {
        	System.out.print("Entered String is pelindrom");
        }
        else {
        	System.out.print("Entered String is not pelindrom");
        }
	}

}
