package com.java.collectionFramework;

import java.util.TreeSet;

public class TreeSetDemo12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet ts=new TreeSet(new NameComparator());
		ts.add(new Employee(1001,"Pavithra","HR"));
		ts.add(new Employee(1002,"Nandini","Manager"));
		ts.add(new Employee(1003,"Harshitha","Team Leader"));
		ts.add(new Employee(1004,"Lucky","Developer"));
		ts.add(new Employee(1005,"Jaswanth","Tester"));
		ts.add(new Employee(1006,"Avi","Backend"));
		System.out.println(ts);
		/*
		 * The output gives the result as sorted Ascending order based on the Names
		 */
		
		//This is for to compare the id
		TreeSet ts1=new TreeSet(new IDComparator());
		ts1.add(new Employee(1001,"Pavithra","HR"));
		ts1.add(new Employee(1003,"Nandini","Manager"));
		ts1.add(new Employee(1004,"Harshitha","Team Leader"));
		ts1.add(new Employee(1002,"Lucky","Developer"));
		ts1.add(new Employee(1006,"Jaswanth","Tester"));
		ts1.add(new Employee(1005,"Avi","Backend"));
		System.out.println(ts1);
	}

}
