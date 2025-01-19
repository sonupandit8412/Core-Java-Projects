package string_Buffer_Builder;

final public class Text {
	
	private int i;
	Text(int i){
		this.i=i;
	}
	
	public Text modify(int i) {
		if(this.i==1) {
			return this;
		}
		else 
			return(new Text(i));
	}

	public static void main(String[] args) {
		Text t1=new Text(10);
		Text t2=t1.modify(100);
		Text t3=t1.modify(10);
		
		System.out.println(t1+"\n...."+t2+"\n...."+t3);
		System.out.println(t1==t2);//F
		System.out.println(t1==t3);//T

	}

}
