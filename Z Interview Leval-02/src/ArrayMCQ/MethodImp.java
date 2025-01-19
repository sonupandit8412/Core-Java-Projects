package ArrayMCQ;

import java.util.Arrays;

public class MethodImp {

	public static void main(String[] args) {
		String a[]= {"Learn","Codding","KeyPoints","Education"};
		
		System.out.println("toString() : "+Arrays.toString(a)+"\n");
    
		System.out.println("asList() : "+Arrays.asList(a)+"\n");
		
		System.out.println("deepToString() : "+Arrays.deepToString(a)+"\n");
		
		int arr[][]= {{10,20},{30,40}};
		System.out.println("deepToString() : "+Arrays.deepToString(arr)+"\n");
		
	}

}
