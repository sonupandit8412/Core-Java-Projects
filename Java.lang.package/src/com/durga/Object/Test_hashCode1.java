package com.durga.Object;

public class Test_hashCode1 {
	int i;
	Test_hashCode1(int i){
	     this.i=i;
	}

	public int hashCode() {
		return i;
	}
	public static void main(String[] args) {
		Test_hashCode1 t1=new Test_hashCode1(10);
		Test_hashCode1 t2=new Test_hashCode1(100);
		System.out.println(t1);
		System.out.println(t2);

	}

}
