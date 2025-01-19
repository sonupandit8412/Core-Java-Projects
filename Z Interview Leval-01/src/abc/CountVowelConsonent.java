package abc;

public class CountVowelConsonent {

	public static void main(String[] args) {
		int vCount=0 , cCount=0;
		
		String str="aeiouSDFKSDNLXKOOAECVNZKVNZXCJVNZXCKJVNXCV";
		
		str=str.toLowerCase();
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || 
			   str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u') {
				vCount++;
			}
			
			
			else {
				cCount++;
			}
		}
     System.out.println("Nomber of vowel: "+vCount);
     System.out.println("Number of consonent: "+cCount);
	}

}
