package abc;
import java.util.Scanner;
public class Fectorial {

	public static void main(String[] args) {
		int fect=1;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the fectorial number");
		int n=s.nextInt();
		
		for(int i=1; i<=n; i++) {
			fect*=i;
		}
		System.out.println("fectorial of ["+n+ "] is -> "+fect);
	}

}
