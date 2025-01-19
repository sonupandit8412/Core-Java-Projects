package p1;

public class CurrentThreadDemo {

	static {
		System.out.println("in SB");
		//retriving currently executing thread referance
		Thread th=Thread.currentThread();
		System.out.println("SB executing in\""+th.getName()+"\" thread\n");
	}
	
	public static void main(String[] args) {
		System.out.println("\nin main method");
		
		//retriving currently executing thread refrence
		Thread th=Thread.currentThread();
		
		System.out.println("Orignal Name and priority of main thred");
		System.out.println("current Thread main: "+th.getName());
		System.out.println("current Thread: "+th.getPriority());
		
		th.setName("xxyy");
		th.setPriority(7);
		
		System.out.println("\nmodufied name and priority of main thread");
		System.out.println("current thread name: "+th.getName());
		System.out.println("current Thread Priority: "+th.getPriority());
	}
}
