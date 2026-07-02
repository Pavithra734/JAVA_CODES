package com.java.Synchronization;

class A
{
	synchronized void foo(B b)
	{
		String name=Thread.currentThread().getName();
		System.out.println(name+"entered A.foo");
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			System.out.println("A Interrupted");
			e.printStackTrace();
		}
		System.out.println(name+"trying to call B.last()");
		b.last();	
	}
	
	synchronized void last()
	{
		System.out.println("Inside A.last");
	}
	
	
}
class B
{
	synchronized void boo(A a)
	{
		String name=Thread.currentThread().getName();
		System.out.println(name+"entered B.boo");
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			System.out.println("B Interrupted");
			e.printStackTrace();
		}
		System.out.println(name+"Trying to call A.last");
		a.last();
	}

	synchronized void last()
	{
		System.out.println("Inside B.last");
	}
}

class DeadLock implements Runnable
{
	A a=new A();
	B b=new B();
	DeadLock()
	{
		Thread.currentThread().setName("main thread");
		Thread t=new Thread(this,"Racing thread");
		t.start();
		a.foo(b);  //get lock on a in this thread
		System.out.println("Back in main thread");
	}
	public void run()
	{
		b.boo(a); //get lock on b in other thread
		System.out.println("Back in other thread");
	}
	public static void main(String args[])
	{
		new DeadLock();
	}
}


