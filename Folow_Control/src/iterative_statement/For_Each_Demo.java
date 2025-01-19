package iterative_statement;

public class For_Each_Demo {

	public static void main(String[] args) {
		int []x= {10,20,30,40,50};
		for(int i=0; i<x.length; i++) {
			System.out.println(x[i]);
		}
		
		System.out.println("----------");
		for(int x1:x) {
			System.out.println(x1);
		}
        
		System.out.println("--for each loop--");
		int [][]y= {{10,20,30},{40,50}};
		for(int i=0; i<y.length; i++) {
			for(int j=0; j<y[i].length; j++) {
				System.out.println(y[i][j]);
			}
		}
		System.out.println("----------");
		for(int[]y1:y) {
			for(int y2:y1) {
				System.out.println(y2);
			}
		}
		System.out.println("----------");
	}

}






















