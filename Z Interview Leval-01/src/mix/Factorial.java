package mix;
import java.util.Scanner;
public class Factorial {

	public static void main(String[] args) {
		int fact=1;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Number");
		int n=s.nextInt();
		
		for(int i=1; i<=n; i++) {
			fact=fact*i;
			//System.out.println("factotial of "+i+" is: "+fact);
		}
       System.out.println("Factorial of "+n+" is: "+fact); 
	}
}
