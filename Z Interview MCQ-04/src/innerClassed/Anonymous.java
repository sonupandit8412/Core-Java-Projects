package innerClassed;

public class Anonymous {

	public static void main(String[] args) {
		new Thread(){
			public void m1() {
				System.out.println("Hi");
			}
		};
		new Thread();
	}
}
