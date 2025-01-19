package ArrayMCQ;

import java.util.Arrays;

public class EqualOperator {

	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		int b[]= {10,20,30,40};
        
		
		
		if(Arrays.equals(a, b)) {
			System.out.println("Both are equals");
		}
		else {
			System.out.println("Both are not equals");
		}
	}

}
