package p1;

public class Book {
	public String bCode,bName,bAuthor;
	int bNo;
	public Book(String a,String b,String c,int d) {
		bCode=a;
		bName=b;
		bAuthor=c;
		bNo=d;
	}
       public void getBook() {
    	   System.out.println("====Book Data====");
    	   System.out.println("bCode:"+bCode);
    	   System.out.println("bName:"+bName);
    	   System.out.println("bAuthor:"+bAuthor);
    	   System.out.println("bNo:"+bNo);
       }
}
