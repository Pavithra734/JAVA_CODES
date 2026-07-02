package com.java.basics;

public class Bank {
	
	private int loanNum;
	private String loanType;
/*	
	public int getLoanNum() {
		return loanNum;
	}

	public String getLoanType() {
		return loanType;
	}

	public int getIntrest() {
		return intrest;
	}
*/
	private int intrest;
	
	static String name;
	
	public Bank()
	{
		loanNum=12345;
		loanType="Personal";
		intrest=20;
	}
	
	public Bank(int loanNum, String loanType, int intrest) {
		
		this.loanNum = loanNum;
		this.loanType = loanType;
		this.intrest = intrest;
	}

	public void display()
	{
		System.out.println(name);
		System.out.println(loanNum);
		System.out.println(loanType);
		System.out.println(intrest);
		
		if(intrest == 10)
		{
			System.out.println("Home Loan");
		}
		else if(intrest == 15)
		{
			System.out.println("Vehicle Loan");
		}
		else if(intrest == 20)
		{
			System.out.println("Personal loan");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
