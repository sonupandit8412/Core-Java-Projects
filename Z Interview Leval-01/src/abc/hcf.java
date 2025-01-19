package abc;
import java.util.Scanner;
public class hcf {

	public static void main(String[] args) {
		int hcf=1;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the n1");
		int n1=s.nextInt();
		System.out.println("Enter the n2");
		int n2=s.nextInt();
		System.out.println("Enter the n3");
		int n3=s.nextInt();
		
		for(int i=1; i<=n1 && i<=n2 && i<=n3; i++) {
			if(n1%i==0 && n2%i==0 && n3%i==0) 
				hcf=i;
		}
		System.out.println("hcf: "+hcf);
	}
}
