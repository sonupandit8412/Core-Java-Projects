//write a program to display the bCode,bName,bAuthor.
package p1;

public class BookData {
	public String bCode, bName,bAuthor;
	
	public BookData(String a,String b,String c) {
		this.bCode=a;
		this.bName=b;
		this.bAuthor=c;
	}
    public void getBookData() {
    	System.out.println("====Book Details====");
    	System.out.println("bCode: "+bCode);
    	System.out.println("bName: "+bName);
    	System.out.println("bAuthor: "+bAuthor);
    }
}
