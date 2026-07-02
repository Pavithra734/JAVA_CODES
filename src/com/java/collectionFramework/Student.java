package com.java.collectionFramework;

public class Student {
	private int stuId;
	private String stuName;
	private String stuDept;
	public int getStuId() {
		return stuId;
	}
	public void setStuId(int stuId) {
		this.stuId = stuId;
	}
	public String getStuName() {
		return stuName;
	}
	public void setStuName(String stuName) {
		this.stuName = stuName;
	}
	public String getStuDept() {
		return stuDept;
	}
	public void setStuDept(String stuDept) {
		this.stuDept = stuDept;
	}
	public Student() {
		
	}
	public Student(int stuId, String stuName, String stuDept) {
		
		this.stuId = stuId;
		this.stuName = stuName;
		this.stuDept = stuDept;
	}
	@Override
	public String toString() {
		return "Student [stuId=" + stuId + ", stuName=" + stuName + ", stuDept=" + stuDept + "]";
	}
	
	

}
