package com.durga.Object;

public class Demo_hashCode {
	
	int i;
	Demo_hashCode(int i){
		this.i=i;
	}
	
	public String toString() {
		return i+" ";
	}

	public int hashCode() {
		return i;
	}
	
	public static void main(String[] args) {
		Demo_hashCode d1=new Demo_hashCode(10);
		Demo_hashCode d2=new Demo_hashCode(100);
		System.out.println(d1);
		System.out.println(d2);

	}

}
