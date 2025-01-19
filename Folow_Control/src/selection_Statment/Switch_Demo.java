package selection_Statment;

public class Switch_Demo {

	public static void main(String[] args) {
		/*
		int x=10;
		switch(x) {
		   
		}
	   //--------------------------------
		int x1=10;
		switch(x) {
		//System.out.println("Hello");  //no valid
		}
		//-------------------------------
		int x3=10;
		int y3=20;
		switch(x) {
		case 10:
			System.out.println(10);
			break;
	//	case y3:
	//		System.out.println(20);
	//		break;
				
		}
*/		System.out.println("-----------");
		int x4=30;
		switch(x4+1) {
		case 30:
		    System.out.println(30);
		case 30+20+30:
			System.out.println(60);
		break;
		}
		
		
		System.out.println("-----------");
		byte x11=123;
		switch(x11+1) {
		case 1:
			System.out.println(1);
			break;
			
		case 2:
			System.out.println(2);
			break;
			
		case 12:
			System.out.println(10);
			break;
		case 1000:
			System.out.println(123);
			break;
		default :
			System.out.println("def");
			System.out.println("-----------");
			
			
		}
		
		
	}

}
