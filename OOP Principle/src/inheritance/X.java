package inheritance;

interface i1{
	int x=10;
	int y=30;
}
interface i2{
	double x=20;
}
interface i3{
	double z=25;
}
class X implements i1,i2,i3 {

	public static void main(String[] args) {
	//	System.out.println(x);
	//	System.out.println(X.x);
		
		System.out.println(i1.x);
		System.out.println(i2.x);
		
		System.out.println(y);
		System.out.println(X.y);
		System.out.println(i1.y);
		
		System.out.println(z);
		

	}

}
