package com.nit.logical;

public class PairSwap {

	public static void main(String[] args) {

        String st="abcd";
        
        char[] ch=st.toCharArray();
        
        for(int i=0; i<ch.length-1; i+=3) {
        	char temp=ch[i];
        	ch[i]=ch[i+1];
        	ch[i+1]=temp;
        }
        System.out.println(ch);
	}
}
