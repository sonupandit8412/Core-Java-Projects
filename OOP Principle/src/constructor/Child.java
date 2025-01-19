package constructor;

class Parant{
	int x=10;
}

public class Child extends Parant {
	int x=20;
    public void m1() {
    	System.out.println(this.x);
    	System.out.println(super.x);
    }
	public static void main(String[] args) {
		Child c=new Child();
		c.m1();
		
	}

}
