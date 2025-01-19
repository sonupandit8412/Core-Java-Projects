package set_5_exception;

public class ArrayLarg {

	public static int getValue(int []arr,int total) {
		
		for(int i=0; i<total; i++) {
			for(int j=i+1; j<total; j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			
		}
//		for(int i=0; i<total; i++) {
//			System.out.print(arr[i]+" ");
//			System.out.println();
//		}
		return arr[total-1];
	}
	
	public static void main(String[] args) {
		int[] a= {4,2,7,12,6,9};
		int[] b= {10,56,89,41,23,5};
		System.out.println();
		System.out.println(getValue(a,a.length));
		System.out.println(getValue(b,b.length));

	}

}
