package constructor;

public class Singalton {

	private static Singalton s=new Singalton();
	private Singalton() {
		
	}
	
	public static Singalton getSingalton() {
		return s;
	}
	
	public static void main(String[] args) {
		Singalton s1=Singalton.getSingalton();
		System.out.println(s);
    
	}

}
