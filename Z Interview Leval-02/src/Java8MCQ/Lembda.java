package Java8MCQ;


interface Shap{
	void Area(int a,int b);
	
	default void Perameter(int x,int y) {
		 System.out.println("Default Method");
	}
	static void Circum(int r) {
		System.out.println("Static Method");
	}
}

public class Lembda {

	public static void main(String[] args) {
		Shap sp=(a,b)->System.out.println("Area of Reactangle: "+a*b);
        sp.Area(10,20);
        
        Shap sp1=(a,b)->System.out.println("Area of triangle: "+(a*b)/2);
        sp1.Area(10,20);
        
       
        sp1.Perameter(15, 10);
        Shap.Circum(15);
	}

}
