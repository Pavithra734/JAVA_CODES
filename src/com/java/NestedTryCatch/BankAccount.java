package com.java.NestedTryCatch;

public class BankAccount {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub'
		int withdraw=100000,balance=20000;
		int deposit;
		if(withdraw<balance)
		{
			deposit=balance-withdraw;
		}
		else
		{
			try
			{
				throw new InsufficientFundsException("No Funds are Available");
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
			
		}

	}

}
