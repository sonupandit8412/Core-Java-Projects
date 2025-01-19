package arraysMCQ;      //Missing Number find & Duplicate remove//

import java.util.*;
 
public class RemoveString {
       	
	public static void main(String[] args) {
	
		String st="Hello Mister india";
		System.out.println(st.charAt(2));
		Set<Character> set=new LinkedHashSet<>();
		
		for(int i=0; i<st.length(); i++) {
			set.add(st.charAt(i));
		}
		for(char ch:set) {
			System.out.print(ch);
		}
  }
}
