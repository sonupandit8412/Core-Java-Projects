package anonymous_inner_class;

class Example{
	void m1(Runnable r) {
		r.run();
	}
}
public class Test {

	public static void main(String[] args) {
		Example e=new Example();
		e.m1(new Runnable(){
			public void run() {
				System.out.println("Run");
			}
		});
	}
}
