package com.java.threadsExamples;

public class PriorityDemo extends Thread {

	@Override
	public void run() {
		
		System.out.println("Thread starts");
		for(int i=0;i<10;i++)
		{
			System.out.println("The value of i : "+i);
			System.out.println(getName()+getPriority());
			
		}
	}

}
