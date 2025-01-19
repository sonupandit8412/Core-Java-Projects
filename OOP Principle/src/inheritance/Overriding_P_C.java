package inheritance;

class par{
	public void property() {
	System.out.println("cash+land+gold");
}

	public void marry() {              //overriding
		System.out.println("Subh laxami");
		
	}
}

class chi extends par{
	public void marry() {               //overriding
		System.out.println("21 year+marry+village");
	}
}

public class Overriding_P_C {

	public static void main(String[] args) {
		par p=new par();
		p.marry();
		
		chi c=new chi();
		c.marry();
		
		par p1=new chi();
		p1.marry();

	}

}
