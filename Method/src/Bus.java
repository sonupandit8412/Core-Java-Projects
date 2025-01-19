
public class Bus {
	void breaks() {
		System.out.println("Break is normal");
	}
}
class redBus extends Bus{
	void breaks() {
		System.out.println("Break is medium");
	}
}
class volvo extends Bus{
	void breaks() {
		System.out.println("Break is disk break");
	}
}
class oldBus extends Bus{
	
}
