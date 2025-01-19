package newaa;

public class Recutsion {
      public static void main(String []args) {
    	  int vCount=0, cCount=0;
    	  
    	  String str="aaaeeeiiiooouu";
    	  
    	  str=str.toLowerCase();
    	  
    	  for(int i=0; i<str.length(); i++) {
    		  
    		  if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i'|| str.charAt(i)=='o'|| str.charAt(i)=='u') {
    			  vCount ++;
    		  }
    		  else if(str.charAt(i)>='a' && str.charAt(i)<='z') {
    			  cCount++;
    		  }
    			  
    	  }
    	  System.out.println("Number of vovel: "+vCount);
    	  System.out.println("Number of consonants: "+cCount);
      }
}
