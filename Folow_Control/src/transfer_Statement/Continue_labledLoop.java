package transfer_Statement;

public class Continue_labledLoop {

	public static void main(String[] args) {
		l1:
		for(int i=0; i<3; i++) {
			for(int j=1; j<3; j++) {
				if(i==j)
					continue l1;
				System.out.println(i+"......"+j);
			}
		}
		System.out.println("-------------");
		for(int i=0; i<3; i++) {
			for(int j=1; j<3; j++) {
				if(i==j)
					continue;
				System.out.println(i+"......"+j);
			}
		}
		System.out.println("-------------");
		for(int i=0; i<3; i++) {
			for(int j=1; j<3; j++) {
				if(i==j)
					break;
				System.out.println(i+"......"+j);
			}
		}
		System.out.println("-------------");
		for(int i=0; i<3; i++) {
			for(int j=1; j<3; j++) {
				if(i==j)
					//break l1;   
				System.out.println(i+"......"+j);
			}
		}
		System.out.println("Not Output");
	}

}



















