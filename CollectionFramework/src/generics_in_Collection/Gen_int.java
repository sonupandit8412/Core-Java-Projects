package generics_in_Collection;

public class Gen_int<Integer> {

	Integer obj;
	Gen_int(Integer obj){
		this .obj=obj;
	}
	
	public void Show() {
		System.out.println("The type of Obj: "+obj.getClass().getName());
	}
	public Integer getObj() {
		return obj;
	}
	
	public static void main(String[] args) {
		Gen_int<Double> g2=new Gen_int<Double>(10.56);
		g2.Show();
		System.out.println(g2.getObj());
		
		

	}

}
