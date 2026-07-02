package com.java.collectionFramework;

import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector v1=new Vector();  //Capacity = 10
		//Vector v1=new Vector(capacity value);
		//Vector v1=new Vector(capacity value, increment value);
		v1.add("Red");
		v1.add("Green");
		v1.add("Blue");
		v1.add("Red");
		v1.add("Maroon");
		v1.add("white");
		v1.add("Black");
		v1.add(null);
		v1.add("1000");
		
		
		System.out.println(v1);
		System.out.println("Capacity is : "+v1.capacity());
		System.out.println("Size is : "+v1.size());
		v1.add("Black");
		v1.add(null);
		v1.add("1000");
		System.out.println("Capacity after adding values is : "+v1.capacity());
		System.out.println("Size after adding values is : "+v1.size());
		
		
		v1.trimToSize();
		System.out.println("Capacity After trimming is : "+v1.capacity());
		System.out.println("Size After trimming is : "+v1.size());
		
		Enumeration e1=v1.elements();
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
		
	}

}
