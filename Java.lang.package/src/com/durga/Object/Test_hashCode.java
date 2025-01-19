package com.durga.Object;

public class Test_hashCode {
	
	int i;
	Test_hashCode(int i){
		this.i=i;
	}
	public String toString() {
		return "i: "+i;
	}
	public static void main(String[] args) {
		Test_hashCode t1=new Test_hashCode(10);
		Test_hashCode t2=new Test_hashCode(100);	
		System.out.println(t1);
		System.out.println(t2);
	}
}
