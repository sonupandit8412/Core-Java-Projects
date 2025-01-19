package mixMCQ;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class MissingNumber {

	public static void main(String[] args) {
		int[]input= {1,1,2,8,11,3,7,5,5,9,9,9};
		
		int[] register=new int[input.length];
		for(int i:input) {
			register[i]=1;
		}
       System.out.println("Missing Number in array");
       
       for(int i=1; i<register.length; i++) {
    	   if(register[i]==0) {
    		   System.out.println(i);
    	   }
       }
     //===============================================
     System.out.println("Duplicated removed");
       
       for(int i=1; i<register.length; i++) {
    	   if(register[i]==1) {
    		   System.out.println(i);
    	   }
       }
     //=============================================
     System.out.print("First largest number -> ");
       
       for(int i=1; i<register.length; i++) {
    	   if(register[i]==1) {
    		   
    	   }
       }
       System.out.println(input.length-1);
     //=============================================
     System.out.print("second largest number -> ");
       
       for(int i=1; i<register.length; i++) {
    	   if(register[i]==1) {
    		   
    	   }
       }
       System.out.println(input.length-2);
    //===================================================
      System.out.println("sorted number");
      List<Integer> l1=Arrays.asList(1,1,2,8,11,3,7,5,5,9,9,9);
      List<Integer> l=l1.stream().sorted().collect(Collectors.toList());
	  System.out.println(l);
	  
	 //===================================================
	  System.out.print("Max Comprator -> ");
      List<Integer> l2=Arrays.asList(1,1,2,8,11,3,7,5,5,9,9,9);
      Integer l3=l2.stream().max((x,y)-> x.compareTo(y)).get();
	  System.out.println(l3);
	  //======================================================
	  System.out.print("Max Comprator -> ");
      List<Integer> l4=Arrays.asList(1,1,2,8,11,3,7,5,5,9,9,9);
      Integer l5=l4.stream().min((x,y)-> x.compareTo(y)).get();
	  System.out.println(l5);
	}
}








