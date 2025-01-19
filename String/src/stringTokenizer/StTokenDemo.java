package stringTokenizer;

import java.util.StringTokenizer;

public class StTokenDemo {

	public static void main(String[] args) {
		StringTokenizer st=new StringTokenizer("Durga Softwarw Solution");
        
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
	}

}
