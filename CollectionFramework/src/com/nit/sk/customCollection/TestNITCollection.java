package com.nit.sk.customCollection;

public class TestNITCollection {

	public static void main(String[] args) {
		NITCollection col=new NITCollection();
		System.out.println("capacity:"+col.capacity());
		System.out.println("size:"+col.size());
		System.out.println("elements:"+col);
        
		col.add("a");
		System.out.println(col);
		col.add("b");
		System.out.println(col);
		col.add(5);
		System.out.println(col);
		col.add(6.7);
		System.out.println(col);
		col.add('p');
		System.out.println(col);
		col.add(true);
		System.out.println(col);
		col.add(null);
		System.out.println(col);
		col.add("a");
		System.out.println(col);
		col.add(5);
		System.out.println(col);
		col.add(6.7);
		System.out.println(col);
		
		System.out.println("capicity:"+col.capacity());
		System.out.println(col);
		
	//	col.add(new Ex(5,6));
		System.out.println(col);
		
		System.out.println("capacity:"+col.capacity());
		System.out.println("size:"+col.size());
		
		col.add(null);
		System.out.println(col);
		
		col.add(true);
		System.out.println(col);
		
		System.out.println();
	}

}
