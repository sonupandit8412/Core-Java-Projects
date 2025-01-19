package inheritance;

class Animal{
	
}
class Monkey extends Animal {
	
}
class tt{
	public void m1(Animal a) {
		System.out.println("Animal version");
	}
	public void m1(Monkey m) {
		System.out.println("Monkey version");
	}
}

public class Overloding_Animal {
	public static void main(String[] args) {
		tt t=new tt();
		
		Animal a=new Animal();
		t.m1(a);             //Animal version
		
		Monkey m=new Monkey();
		t.m1(m);             //monkey version
		
		Animal a1=new Monkey();
		t.m1(a1);            //Animal version
		
	}

}
