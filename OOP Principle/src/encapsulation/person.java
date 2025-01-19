package encapsulation;

public class person {
    static final int eyes=2;
    static final int ears=2;
    static final int hands=2;
    static final int legs=2;
    
    String name;
    double height;
    double weight;
    
    public person(String name,double height,double weight) {
    	this.name=name;
    	this.height=height;
    	this.weight=weight;
    }
    
    @Override
	public String toString() {
		return "person [name=" + name + ", height=" + height + ", weight=" + weight + "]";
	}

	public static void main(String[]args) {
    	person p1=new person("Dhoni",5.9,85);
    	System.out.println(p1);
    	person p2=new person("Yovi",6,9);
    	System.out.println(p2);
    }
}
