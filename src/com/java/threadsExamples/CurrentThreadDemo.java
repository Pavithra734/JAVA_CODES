package com.java.threadsExamples;

public class CurrentThreadDemo {
	
	
	public void display()
	{
		Thread t1=Thread.currentThread();
		System.out.println(t1);
		
		System.out.println(t1.getName());
		System.out.println(t1.getPriority());
		
		t1.setPriority(10);
		t1.setName("Thread One");
		
		System.out.println(t1.getName());
		System.out.println(t1.getPriority());
		System.out.println(t1);
		
		
		
	}

}
