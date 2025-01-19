package string;

public class NotAllow2 {

	public static void main(String[] args) {
		String st="kjfhcvbcvbsfkjjgjgggdgkportpitsf7845";
		char []ch=st.toCharArray();
		
		for(int i=0; i<=st.length(); i++) {
			
			if(ch.length<=25) {
			System.out.println("Length:- "+ch.length+"\n"+st);
				break;
			}
			else {
			System.out.println("Don't pass more 25 to charector");
				break;
			}
		}
	}

}
