package static_non_Static_Excution_OOP;

public class Singleton_Classes {

	private static Singleton_Classes s= new Singleton_Classes();
	private Singleton_Classes() {
		System.out.println("Singleton_Classes.....!");
	}
	public static Singleton_Classes getSingleton_Classes() {
		System.out.println("Singleton_Classes get");
		return s;
	}
	public static void main(String[] args) {
		
		Singleton_Classes S1=Singleton_Classes.getSingleton_Classes();
	}
}
