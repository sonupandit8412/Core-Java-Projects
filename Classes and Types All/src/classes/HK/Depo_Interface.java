package classes.HK;

interface Vehical{
	public void engine();
	public void breaks();
}

abstract class Bus implements Vehical{
	public void breaks() {
		System.out.println("Bus has two brwaks");
	}
}

class ReadBus extends Bus{
	public void engine() {
		System.out.println("ReadBus capacity is 40km/h");
	}
}
class Volvo extends Bus{
	public void engine() {
		System.out.println("Volvo engine capicity is 110 kmph");
	}
}

class Driver{
	public void assignVehical(Vehical v) {
		v.engine();
		v.breaks();
	}
}


public class Depo_Interface {
        public static void main(String[]args) {
        	Driver d1=new Driver();
        	d1.assignVehical(new Volvo());
        	
        	Driver d2=new Driver();
        	d2.assignVehical(new ReadBus());
        }
}
























