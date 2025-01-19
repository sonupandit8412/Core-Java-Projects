package com.nit.array;

import java.util.Arrays;

public class StDetails {

	public static void main(String[] args) {
		Student s1=new Student(System.in);
		s1.setsNo(101);
		s1.setsName("HK");
		s1.setCourse("java");
		s1.setFee(2500);
		
			Student s2=new Student(102,"BK","Acting",3500);
			Student[] sa=new Student[3];
		
		
		//System.out.println();
		
		sa[0]=new Student(System.in);
		sa[0].setsNo(101);
		sa[0].setsName("HK");
		sa[0].setCourse("java");
		sa[0].setFee(2500);
		
		//System.out.println(sa[0]);
		//System.out.println(sa[0]).toString());
		sa[1]=new Student(102,"balyababu","Acting",3500);
		System.out.println(sa[1].toString());
		
	}

}
