package m2;
import java.util.Scanner;
public class SumOfEven {

	public static void main(String[] args) {
		int sum=0;
		int n;
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value");
		n=s.nextInt();
		
		for(int i=0; i<=n; i++) {
			
			if(i%2==0) {
			sum=sum+i;
			}
		}
        System.out.println("Sum of ["+n+"] even Number is ->"+sum);
	}

}
