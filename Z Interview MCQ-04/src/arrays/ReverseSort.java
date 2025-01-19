package arrays;

import java.util.*;
import java.util.stream.Collectors;

public class ReverseSort {
	     
	public static void main(String[] args) {
       String str="sonu";
       char []ch=str.toCharArray();
       
       for(int i=0; i<str.length()-1; i+=3) {
    	   char temp=ch[i];
    	   ch[i]=ch[i+1];
    	   ch[i+1]=temp;
       }
       System.out.println(ch);
	}
	   
}


