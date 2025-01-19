package p2;

public class BankAccount {
       //Bank Account properties
	private long accNo;
	private double balance;
	private String userName;
	private String passWord;
	
	//Parameterized constructor to initialized instance
	public BankAccount(long accNo,double balance,String userName,String psassWord) {
		this.accNo=accNo;
		this.balance=balance;
		this.userName=userName;
		this.passWord=passWord;
	}
	//BankAccount behavior(an operation complete transaction)
	public void deposite(double amt) {
		if(amt<=0) {
			//throw new InvalidAmountException();
		}
	}
}
