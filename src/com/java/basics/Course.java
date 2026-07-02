package com.java.basics;
//course id,name fees
public class Course {
	private int cid;
	private String cname;
	private int cfee;
	
	public Course()
	{
		System.out.println("Constructor with 0 arguments");
	}
	
	public Course(int cid)
	{
		System.out.println("Constructor with 1 arguments");
		this.cid=cid;
		System.out.println("Course name is "+cid);
	}
	
	public Course(String cname)
	{
		System.out.println("Constructor with 1 arguments");
		this.cname=cname;
		System.out.println("Course name is "+cname);
		
	}
	/*
	public Course(int cfee)
	{
		System.out.println("Constructor with 1 arguments");
		this.cfee=cfee;
		System.out.println("Course fee is "+cfee);
	}
	*/
	
	public Course(int cid, String cname)
	{
		System.out.println("Constructor with 2 arguments");
		this.cid=cid;
		this.cname=cname;
		System.out.println("Course name is "+cid);
		System.out.println("Course name is "+cname);
	}
	
	public Course(int cid,int cfee)
	{
		System.out.println("Constructor with 2 arguments");
		this.cid=cid;
		this.cfee=cfee;
		System.out.println("Course name is "+cid);
		System.out.println("Course fee is "+cfee);
	}
	
	public Course(String cname,int cfee)
	{
		System.out.println("Constructor with 2 arguments");
		this.cname=cname;
		this.cfee=cfee;
		System.out.println("Course name is "+cname);
		System.out.println("Course fee is "+cfee);
	}
	
	public Course(int cid,String cname,int cfee)
	{
		System.out.println("Constructor with 3 arguments");
		this.cid=cid;
		this.cname=cname;
		this.cfee=cfee;
		System.out.println("Course id is "+cid);
		System.out.println("Course name is "+cname);
		System.out.println("Course fee is "+cfee);
		
	}
}
