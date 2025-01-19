package p1;

public class Cd {
	private Cd() {
		System.out.println("Cd no arg constructor");
	}
	public Cd(String s) {
		System.out.println("Cd string constructor");
	}
	public void m1() {
		System.out.println("Cd m1");
	}

}
