package mixMCQ;

import java.util.Arrays;

public class SecongNumberLargest {
	
	public static int getSecond(int[]a,int total) {
		int temp;
		for(int i=0; i<total; i++) {
			for(int j=i+1; j<total; j++) {
				if(a[i]>a[j]) {
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				
				}
			}
		}
		System.out.println();
		return a[total-2];
	}

	public static void main(String[] args) {
		int a[]= {1,2,5,6,3,2};
		int b[]= {44,66,99,77,33,22,55};
		
		System.out.println("second largest "+getSecond(a,6));
		System.out.println("second largest "+getSecond(b,7));

		int g[]= {12,14,80,63,78};
		Arrays.sort(g);
		for(int i=0; i<g.length; i++) {
			
			System.out.print(g[i]+" ");
	}
		System.out.println();
		System.out.println(g.length);
	}
}
