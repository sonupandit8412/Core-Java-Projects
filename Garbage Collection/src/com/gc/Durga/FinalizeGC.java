package com.gc.Durga;

public class FinalizeGC {

	public FinalizeGC(String string) {
		System.out.println();
	}
	public static void main(String[] args) {
		//String s=new String("durga");
		FinalizeGC s=new FinalizeGC("durga");
		s=null;
		System.gc();
		
		System.out.println("End of main");

	}
	public void finalize() {
		System.out.println("finalize method call");
	}

}
