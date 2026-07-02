package com.java.collectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> al=new ArrayList<String>(); //Here the default capacity is 10
		
		al.add("Red");
		al.add("Blue");
		al.add("Green");
		al.add("Maroon");
		al.add("Blue");		//Allows duplicates
		//Heterogeneous Data
		//al.add(10);
		
		al.add(null);
		
		System.out.println(al);
		System.out.println(al.size());
		//Size is Resizable
		al.add("Hello");
		System.out.println(al);
		System.out.println(al.size());
		//Getting data from index
		System.out.println(al.get(3));
		//Addition of object
		al.add(2,"Black");
		System.out.println("After inserting : "+al);
		
		al.set(4, "Pink");//It is used to replace the object with that position
		System.out.println("After Replacing : "+al);
		
		System.out.println(al.remove(7));
		System.out.println(al);
		
		//It is just like a for loop used to travse 
		Iterator<String> it=al.iterator();
		while(it.hasNext())
		{
			System.out.print(it.next()+" ");
		}
		
		ListIterator<String> lit=al.listIterator();
		System.out.println();
		System.out.println("In forward direction");
		while(lit.hasNext())
		{
			System.out.print(lit.next()+" ");
		}
		System.out.println();
		System.out.println("In backward direction");
		while(lit.hasPrevious())
		{
			System.out.print(lit.previous()+" ");
		}
		

	}

}
