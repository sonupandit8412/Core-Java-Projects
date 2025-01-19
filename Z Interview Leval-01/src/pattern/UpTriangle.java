package pattern;

public class UpTriangle {

	public static void main(String[] args) {
		int n=5;
		
		for(int i=0; i<=n; i++) {
			for(int j=n-i; j>=0; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
      System.out.println("-------------");
      
      int m=5;
      
      for(int i=m; i>=1; i--) {
    	  for(int j=m-i; j>=0; j--) {
    		  System.out.print("*");
    	  }
    	  System.out.println();
      }
	}

}
