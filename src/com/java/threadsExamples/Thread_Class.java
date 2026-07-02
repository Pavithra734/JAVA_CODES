package com.java.threadsExamples;

public class Thread_Class extends Thread {
	public void run()
	{
		for(int i=0;i<=10;i++)
		{
			System.out.println("From run method");
			System.out.println("The value of i is : "+i);
			System.out.println();
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				System.out.println("Exception raises");
				
			}
		}
	}

}
