package com.java.collectionFramework;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet ts=new TreeSet();
		ts.add("Red");
		ts.add("Blue");
		ts.add("Green");
		ts.add("Maroon");
		ts.add("Black");
		/*
		 * ts.add(null);
		 *ts.add(123);
		 *Tree set doesn't allow the null values and hetero geneous values.
		 *If we try to add those values then we get the null pointer exception and 
		 *class cast exception.
		 */
		System.out.println("The objects in sorted order is "+ts);
		Iterator i=ts.iterator();
		while(i.hasNext())
		{
			System.out.print(i.next()+ " ");
		}
		System.out.println();
		System.out.println("Descending order is :");
		Iterator it=ts.descendingIterator();
		while(it.hasNext())
		{
			System.out.print(it.next()+" ");
		}	
	}

}
