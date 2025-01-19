       //Find missing number and remove Dublicate//
package arraysMCQ;

public class MissingNumberArray {

	public static void main(String[] args) {
		int[] input= {1,1,2,3,3,3,2,1,4,7,8,13,5,5,7,9,9,9};
		
		int[] reg=new int[input.length];
		
		for(int i:input) {
			reg[i]=1;
		}
        System.out.println("This is missing number");
        
        for(int i=1; i<reg.length; i++) {
        	if(reg[i]==0) {
        		System.out.println(i);
        	}
        }
	}
}
