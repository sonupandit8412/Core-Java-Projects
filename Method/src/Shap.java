
interface Shap {
	abstract void findArea();
}
class Rectangle implements Shap{
	double l;
	double b;
	public void findArea() {
		System.out.println("rectangle area: "+(l*b));
	}
}
class Squire implements Shap{
	double a;
	public void findArea() {
		System.out.println("Squire area: "+(a*a));
	}
}
class Circle implements Shap{
	double r;
	double PI;
	public void findArea() {
		System.out.println("Circle area: "+(PI*r*r));
	}
}
class Triangle implements Shap{
	double b;
	double h;
	public void findArea() {
		System.out.println("Triangle area: "+(b*h)/2);
	}
}













