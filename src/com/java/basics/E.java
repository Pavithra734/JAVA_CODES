package com.java.basics;

public class E {
	
	 int cId;
	static String cDept;
	
	static
	{
		System.out.println("Statement from static block");
	}
	
	public int getcId() {
		return cId;
	}

	public String getCname() {
		return cname;
	}

	private String cname;
	
	public E()
	{
		cId=101;
		cname="CODEGNAN";
		System.out.println("Statement from constructor");
	}
	
	public void showValues()	//Non-static or Instance Method
	{
		System.out.println(cId);
		System.out.println(cname);
	}
	
	public static void display()   //Static Method
	{
		/*System.out.println(cId);
		System.out.println(cname);*/
		System.out.println(cDept);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}
