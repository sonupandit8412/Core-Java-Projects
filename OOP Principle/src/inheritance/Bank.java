package inheritance;

public class Bank {
  private double balance;
  
  public void setBalance(double balance) {
	  //add validation logic to check correct or not
	  this.balance=this.balance+balance;
  }
  public double getBalance() {
	  return balance;
  }
  
 
public static void main(String[]args) {
	  Bank b=new Bank();
	  b.setBalance(5000);
	 
	  System.out.println(b.getBalance());
  }
}



