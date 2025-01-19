package transfer_Statement;

public class Break_InsideLabledLoop {

	public static void main(String[] args) {
		int x=0;
		l1:
		{
			System.out.println("begin");
			if(x==0)
				break l1;
			System.out.println("Hello");
		}
	}
}
