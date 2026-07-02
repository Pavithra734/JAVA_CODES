package com.java.collectionFramework;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Student> l1=new LinkedList<>();
		l1.add(new Student(101,"Pavithra","CSE"));
		l1.add(new Student(102,"Avi","ECE"));
		l1.add(new Student(103,"Reddy","EEE"));
		l1.add(new Student(101,"Pavithra","CSE"));
		System.out.println(l1);	
		System.out.println(l1.get(2));
		System.out.println(l1.getFirst());
		System.out.println(l1.getLast());
		l1.add(new Student(104,"Mekala","Civil"));
		System.out.println(l1);
		System.out.println(l1.removeFirst());
		System.out.println(l1.removeLast());
		System.out.println(l1);
		
		Iterator<Student> i=l1.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		
		ListIterator<Student> li=l1.listIterator();
		while(li.hasNext())
		{
			System.out.println(li.next());
		}
		while(li.hasPrevious())
		{
			System.out.println(li.previous());
		} 

	}

}
