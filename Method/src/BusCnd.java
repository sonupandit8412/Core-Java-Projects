
public class BusCnd {

	public static void main(String[] args) {
		Bus bus;
		redBus r=new redBus();
		r.breaks();
		System.out.println();
		
		oldBus o=new oldBus();
		o.breaks();
		System.out.println();
		
		volvo v=new volvo();
		v.breaks();
		

	}

}
