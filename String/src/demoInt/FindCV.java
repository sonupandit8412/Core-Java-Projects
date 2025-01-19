package demoInt;

public class FindCV {

	public static void main(String[] args) {
		int cCount=0;
		int vCount=0;
		
		String str="aeiou";
		
		str=str.toLowerCase();
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o'
		          || str.charAt(i)=='u')
			{
				vCount++;
			}
		else{
			cCount++;
		}	
		}
		System.out.println("Vowel "+vCount);
		System.out.println("Consonent "+cCount);
	}
}
