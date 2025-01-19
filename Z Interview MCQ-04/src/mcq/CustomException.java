package mcq;

class MyCustomEx extends Exception{
	
}

public class CustomException {

	public static void main(String[] args) {
		
		try {
			throw new MyCustomEx();
		} catch (MyCustomEx e) {
			System.out.println("Catched My custom Exception...");
			System.out.println(e.getMessage());
		}
		System.out.println("rest the code.......");
	}
}
