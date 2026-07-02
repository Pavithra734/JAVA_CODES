package com.java.basics;

public class StrongNumber {
	int sum=0;
	
	
	
	
	int strFun(int n)
	{
		int fact=1;
		if(n!=0)
		{	
		 int temp=n;
		 int last=n%10;
		 for(int i=1;i<=last;i++)
		 {
			 fact=fact*i;
		 }
		 sum=sum+fact;
		 return strFun(n/10);
		 
	   }
	  else
	  {
	 	return sum;
	  }
	}	

}
