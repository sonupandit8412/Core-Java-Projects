package encapsulation;

public class BankAccount {
     private long accNum;
     private String accHName;
     private double balance;
     
      void setaccNum(long accNum) {
    	 this.accNum=accNum;
     }
     long getaccNo() {
    	 return accNum;
     }
     void setaccHName(String accHName) {
    	 this.accHName=accHName;
     }
     String grtaccHName() {
    	 return accHName;
     }
     void setbalence(double balance)throws IllegalArgumentException{
    	 if(balance<=0)throw new IllegalArgumentException("Don't pass either -ve number or zero as balance");
    		 this.balance=this.balance+balance;
     }
     double getbalance() {
    	 return balance;
     }
     public static void main(String[]args) {
    	 BankAccount acc1=new BankAccount();
    try {
    	acc1.setaccNum(-500);
    	System.out.println(acc1.getbalance());
    	
    	acc1.setbalence(10000);
    	System.out.println(acc1.getbalance());
    	}
    	catch(IllegalArgumentException e) {
    		System.out.println("error: "+e.getMessage());
    	}
     }
}
