package com.java.basics;

public class Armstrong {
	int sum=0;
	
	int armFun(int n)
	{
		//int digits = String.valueOf(n).length();
		int temp;
		if(n!=0)
		{
			temp=n%10;
			sum=sum+temp*temp*temp;
			//sum = sum + (int)Math.pow(temp, digits);
			return armFun(n/10);
			
		}
		else
		{
			return sum;
		}
	}

}
