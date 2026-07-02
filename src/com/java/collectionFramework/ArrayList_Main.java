package com.java.collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_Main {

	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<>();
		al.add(new Employee(120,"Pavithra","Developer"));
		al.add(new Employee(122,"Avi","Trainee"));
		al.add(new Employee(123,"Reddy","Manager"));
		al.add(new Employee(120,"Pavithra","Developer"));
		System.out.println(al);
		System.out.println(al.get(0));
		al.set(1,new Employee(130,"Jaswanth","Hardware"));
		System.out.println(al);
		
		Iterator<Employee> it=al.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
	}

}
