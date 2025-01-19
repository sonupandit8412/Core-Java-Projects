package typeConversion;

class Aa{
	protected int show() {
		System.out.println("Aa");
		return 0;
	}
}

class Bb extends Aa{
	public int  show() {
		System.out.println("Bb");
		return 0;
	}
}

public class UpDoun {

	public static void main(String[] args) {
		//Up-casting
		Aa ob1=new Bb();
		//B ob2=new B();

		//doun-casting
		Bb ob3=(Bb) ob1;
		ob3.show();
	}

}












