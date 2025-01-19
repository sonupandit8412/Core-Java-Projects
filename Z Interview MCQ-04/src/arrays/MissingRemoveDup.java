package arrays;  //find missing number & remove duplicate

public class MissingRemoveDup {
        public static void main(String[] args) {
			int []arr={1,4};
			int []reg=new int[9];
			
			for(int i:arr) {
				reg[i]=1;
			}
			for(int i=1; i<reg.length; i++) {
				if(reg[i]==0) {
					System.out.println(i);
				}
			}
		}
}
