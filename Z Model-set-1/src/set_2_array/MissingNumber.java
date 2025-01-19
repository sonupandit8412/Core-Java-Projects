package set_2_array;

public class MissingNumber {

	public static void main(String[] args) {
		
		int[] a= {1,1,2,3,5,5,7,9,9,9};

		int[] register=new int[a.length];
		for(int i:a) {
			register[i]=1;
		}
		System.out.println("Missing number in array");
		
		for(int i=1; i<register.length; i++) {
			if(register[i]==0) {
				System.out.println(i);
			}
		}
	} 
}
