package boxing_Clone.durga;

class Cat1{
	public static final Cat1 i = null;
	int j;
	public Object c;
	Cat1(int j){
		this.j=j;
	}
}
class Dog1 implements Cloneable{
	Cat1 c;
	int i;
	Dog1(Cat1 c,int i){
		this.c=c;
		this.i=i;
	}
public Object Clone()throws CloneNotSupportedException{
	Cat1 c1=new Cat1(c.j);
	Dog1 d=new Dog1(c1,i);
	return d;
}
}

public class DeepCloning {

	public static void main(String[] args) throws CloneNotSupportedException {
		Cat1 c1=new Cat1(20);
		Dog1 d1=new Dog1(c1,10);
		System.out.println(d1.i+"....."+d1.c.j);
		
		Dog1 d2=(Dog1)d1.Clone();
		d2.i=888;
		d2.c.j=999;
		System.out.println(d1.i+"....."+d1.c.j);

	}

}
