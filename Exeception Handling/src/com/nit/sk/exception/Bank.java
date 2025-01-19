package com.nit.sk.exception;

public interface Bank{
	public void deposite(double amt) throws invalidAmountException;
	public double withdraw(double amt)throws inSufficentFundsException;
	public void balanceEnquery();
}
