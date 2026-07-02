package com.java.Synchronization;


//program to implement synchronized block //
class CallMe
{
	void call(String msg)
	{
		System.out.print("[ "+msg);
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			System.out.println("INTERRUPTED");
		}
		System.out.println(" ]");
	}
}
class Caller implements Runnable
{
	String msg;
	CallMe target;
	Thread t;

	public Caller(CallMe targ,String s)
	{
		target=targ;
		msg=s;
		t=new Thread(this);
		t.start();
	}
	
	public void run()
	{
		synchronized(target)
		{
			target.call(msg);
		}
	}
}
class SynchBlock
{
	public static void main(String args[])
	{
		CallMe c=new CallMe();
		Caller obj1=new Caller(c,"thread1");
		Caller obj2=new Caller(c,"thread2");
		Caller obj3=new Caller(c,"thread3");
		
		//wait for threads to finish
		try
		{
			obj1.t.join();
			obj2.t.join();
			obj3.t.join();
		}
		catch(InterruptedException e)
		{
			System.out.println("INTERRUPTED");
		}
	}
}	 

