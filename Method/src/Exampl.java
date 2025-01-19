
public class Exampl {
	static int a;
	static int b;

	static{
		//Initialization logic
	//	int a=15;        //local variable of this static block
	//	int b=20;

		a=15;           //to initialize with dynamic value
		b=20;
       System.out.println(a+b);
	   System.out.println("SB is executed");
	}
	static void set(int p,int q){     //no variable shadoing

	//	static void set(int a,int b){    //with variable shadoing
		
		a=15;
		b=16;

		a=p;
		b=q;

		a=a;
		b=b;
        
        Exampl.a=a;
		Exampl.b=b;

		System.out.println("SM is executed");
	}
static void display(){
	System.out.println(a+"  "+b);
}

public static void main(String[]arg){
	System.out.println("main start");
	System.out.println(a+"  "+b);
	display();

	set(50,60);

    System.out.println(a+"  "+b);
	display();

	set(70,80);

	System.out.println(a+"  "+b);
	display();

	System.out.println("main end");
}

}
