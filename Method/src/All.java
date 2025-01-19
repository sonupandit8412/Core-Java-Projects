import java.util.Scanner;
public class All {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		System.out.println("add value");
		addition a=new addition();
		System.out.println("value of x");
		int x1=s.nextInt();
		System.out.println("value of y");
		int y1=s.nextInt();
		
		System.out.println("sub value");
		substraction su=new substraction();
		System.out.println("value of x");
		int x2=s.nextInt();
		System.out.println("value of y");
		int y2=s.nextInt();
		
		System.out.println("mul");
		multiplication m=new multiplication();
		System.out.println("value of x");
		int x3=s.nextInt();
		System.out.println("value of y");
		int y3=s.nextInt();
		
		System.out.println("div value");
		division d=new division();
		System.out.println("value of x");
		int x4=s.nextInt();
		System.out.println("value of y");
		int y4=s.nextInt();
		
		System.out.println("mod value");
		modivision md=new modivision();
		System.out.println("value of x");
		int x5=s.nextInt();
		System.out.println("value of y");
		int y5=s.nextInt();
		
		System.out.println("add: "+a.add(5, 10));

		
		
		System.out.println("====Value all====");
		System.out.println("sub: "+a.add(x1,y1));
		System.out.println("Sub: "+su.sub(x2,y2));
		System.out.println("mul: "+m.mul(x3,y3));
		System.out.println("mod: "+md.mod(x4, y4));
	}

}
