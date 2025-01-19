package set_1;

public class HCF {

	public static void main(String[] args) {
		// find gcd between n1 and n2
        int n1=81, n2=153;
        
        //internally set to GCD
        int gcd=1;
        
        for(int i=1; i<=n1 && i<=n2; ++i) {
        	//check if i perfectly devideds both n1 & n2
        	if(n1%i==0 && n2%i==0) {
        		gcd=i;
        	}
        }
        System.out.println("GCD of n1 "+gcd);
	}

}
 