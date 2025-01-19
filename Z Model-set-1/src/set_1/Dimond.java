package set_1;

public class Dimond {

	public static void main(String[] args) {
		
		int n=4;
		//uppar part
		for(int i=1; i<=n; i++) {
			//spac
			for(int j=1; j<=n-1; j++) {
		 		System.out.println(" ");
			}
			for(int j=1; j<=2*i-1; j++) {
				System.out.println("*");
			}
			System.out.println();
		}
        //lower part
		for(int i=n; i>=1; i--) {
			//spac
			for(int j=1; j<=n-1; j++) {
				System.out.println(" ");
			}
			for(int j=1; j<=2*i-1; j++) {
				System.out.println("*");
			}
			System.out.println();
		}
	}

}
