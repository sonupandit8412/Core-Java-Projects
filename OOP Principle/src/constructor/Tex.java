package constructor;

public class Tex {
	
	Tex(){
	 this(10);
	 System.out.println("no-args");
	}
    
	Tex(int i){
		this(10.5);
		System.out.println("int-args");
	}
	Tex(double d){
		System.out.println("double-args");
	}

	public static void main(String[] args) {
		Tex t1=new Tex();
		System.out.println("---------------");
		Tex t2=new Tex(10);
		System.out.println("---------------");
		Tex t3=new Tex(10.5);
		System.out.println("---------------");
		Tex t4=new Tex(10l);
		
	}

}
