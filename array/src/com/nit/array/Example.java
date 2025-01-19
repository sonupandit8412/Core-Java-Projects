package com.nit.array;

public class Example {

	public static void main(String[] args) {
		byte b1=1;
		byte b2=2;
		byte b3=3;
		byte b4=4;
		
	//	int []  i;
	//	int i1[];
		
		//int i[][];
		//int [][][]i1;
		//int [][][][]i3;
		
		//int i[][]j;
		
		//int []p,q[];
		//int []p[]q;
		
		//String[]s=new String[5];
		//int[] ia1=new int[];
		
		//int[] i1=new int['a'];
		int[]i1=new int[2];
		//int[]i2=new int[-4];
		int[]i3=new int['a'];
		//int[]i4=new int["a"];
		//int[]i5=new int[34.5];
		int[]i6=new int[(int)45.34];
	//	int[]i9=new int[0];
	//	int[]i7= {};
		//int[3]i8= {1,2,3};
		Thread[] th=new Thread['a'];
		
		
		System.out.println(i3[91]);
		System.out.println(i6.length);
		System.out.println(i3[(int) 34.56]);
		System.out.println(i3.length);
		//System.out.println(i3["a"]);
		System.out.println(th.length);
		
		
	}

}
