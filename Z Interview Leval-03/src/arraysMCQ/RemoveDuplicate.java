package arraysMCQ;

import java.util.LinkedHashSet;

public class RemoveDuplicate {
	
	public static void removeDublicateChar(String str) {
    LinkedHashSet<Character> set=new LinkedHashSet<>();
		
		for(int i=0; i<str.length(); i++) {
			set.add(str.charAt(i));
		}
		for(Character ch:set) {
			System.out.print(ch);
		}
	}

	public static void main(String[] args) {
		//String str="java is aaa very easy jlajnsfkdjvbvnc";
		removeDublicateChar("java is aaa very easy jlajnsfkdjvbvnc");
	}

}
