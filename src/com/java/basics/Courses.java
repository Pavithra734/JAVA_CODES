package com.java.basics;

public class Courses {
	private int cid;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getCprice() {
		return cprice;
	}
	public void setCprice(int cprice) {
		this.cprice = cprice;
	}
	private String cname;
	private int cprice;
	public Courses()
	{
		
	}
	public Courses(int cid, String cname, int cprice) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.cprice = cprice;
	}
	@Override
	public String toString() {
		return "Courses [cid=" + cid + ", cname=" + cname + ", cprice=" + cprice + "]";
	}
	
	
	

}
