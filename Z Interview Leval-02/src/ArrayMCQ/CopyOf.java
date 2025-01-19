package ArrayMCQ;
import java.util.*;
public class CopyOf {

	public static void main(String[] args) {
		int sum=0;
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array values");
        for(int i=0; i<a.length; i++) {
        	a[i]=sc.nextInt();
        }
        
        for(int i=0; i<a.length; i++) {
        	System.out.print(a[i]+" ");
        	sum+=a[i];
        }
        System.out.println("\nSum of array: "+sum);
        System.out.println("Avrage of array: "+sum/5);
        
        int []a2=Arrays.copyOf(a, 6);
        a2[5]=100;
        System.out.println("\ndata in array 2");
        for(int i=0; i<a2.length; i++) {
        	System.out.print(a2[i]+" ");
        }
	}

}
