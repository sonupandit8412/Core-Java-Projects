package Java8MCQ;

interface Calcluter{
	void SwitchOn(int n);
	
}

public class FunctionalInterface {

	public static void main(String[] args) {
		Calcluter cal=(t)->System.out.println("Switch on");
		cal.SwitchOn(3);

	}
}
