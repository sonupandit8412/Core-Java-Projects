package set_2_array;

import java.util.LinkedHashSet;

public class RemoveDublicateChar {

	public static void main(String[] args) {
		String str="java is a programming language";
		
		LinkedHashSet<Character> set=new LinkedHashSet<>();
        
		for(int i=0; i<str.length(); i++) {
			set.add(str.charAt(i));
		}
		for(Character ch:set) {
			System.out.print(ch);
		}
		 
	}
}
