package pattern;

public class Rectangle {

	public static void main(String[] args) {
		int m=8;
		int n=6;
		
		for(int i=1; i<=n; i++) {
			
			for(int j=1; j<=m; j++) {
				
				if(i==1 || i==n || j==1 || j==m) 
					System.out.print("1 ");
				
				else 
					System.out.print("  ");
			
			}
			System.out.println();
		}

	}

}
