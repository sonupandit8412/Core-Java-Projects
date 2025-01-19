package com.nit.sk.exception;


class HDFCBank implements Bank {
	private double balance;
	
	public void deposite(double amt) throws invalidAmountException{
		if(amt<=0) {
			throw new invalidAmountException(amt+"is invalid amount");
		}
		balance=balance+amt;
	}
	public double withdraw(double amt) throws inSufficentFundsException{
		if(balance<amt) {
			throw new inSufficentFundsException("in sufficent Exception");
		}
		balance=balance-amt;
		return amt;
	}
	public void balanceEnquery() {
		System.out.println("Current balance:"+balance);
	}

}
