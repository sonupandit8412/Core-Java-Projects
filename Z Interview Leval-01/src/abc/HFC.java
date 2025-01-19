package abc;

public class HFC {

	public static void main(String[] args) {
		int n1=81, n2=153, n3=180;
		int hcf=1;
		
		for(int i=1; i<=n1 && i<=n2 && i<=n3; i++) {
			if(n1%i==0 && n2%i==0 && n3%i==0)
				hcf=i;
			
		}
       System.out.println("HCF OF "+n1+" , "+n2+" and "+n3+" is "+hcf);
	}

}
