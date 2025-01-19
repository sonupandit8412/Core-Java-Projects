package generics_in_Collection;

public class Gen<Sttring> {
	
	String Name;
	Gen(String Name){
		this.Name=Name;
	}
	public void Show() {
		System.out.println("Type of String: "+Name.getClass().getName());
		
	}
	public String toString() {
		return Name;
	}

	public static void main(String[] args) {
		Gen<String> g1=new Gen<String>("Durga");
        g1.Show();
        System.out.println(g1.toString());
        
       
	}

}













