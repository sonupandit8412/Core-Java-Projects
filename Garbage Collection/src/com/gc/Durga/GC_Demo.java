package com.gc.Durga;

public class GC_Demo {
    
	GC_Demo i;
	
	public static void main(String[] args) {
		GC_Demo t1=new GC_Demo();
		GC_Demo t2=new GC_Demo();
		GC_Demo t3=new GC_Demo();
		
		t1.i=t2;
		t2.i=t3;
		t3.i=t1;
		
		t1=null;
		t2=null;
		t3=null;
		
	}
}
