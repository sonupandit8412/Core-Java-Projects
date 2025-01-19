   //sorting ,assending,desending,reverse,1,2,3.....largest value,equals
package arraysMCQ;

import java.util.Arrays;

public class LargestValueOfArray {
	
	public static int  getFirst(int[] a,int total) {
		int temp;
		for(int i=0; i<total; i++) {
			for(int j=i+1; j<total; j++) {
			 if(a[i]>a[j]) {
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
		System.out.print(a[i]+"  ");
	  }
		return a[total-1];
	}
	public static void main(String[] args) {
		int a[]= {1,2,5,6,3,2};
		int b[]= {44,66,99,77,33,22,55};
		
		System.out.println("\nfirst largest value: "+getFirst(a,6));
		System.out.println("\nfirst largest value: "+getFirst(b,7));
		boolean bol=Arrays.equals(a,b);
		System.out.println("A==B :  "+bol);
	}
}
