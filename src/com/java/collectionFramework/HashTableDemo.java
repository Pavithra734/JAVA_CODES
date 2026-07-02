package com.java.collectionFramework;

import java.util.Enumeration;
import java.util.Hashtable;

public class HashTableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable hs=new Hashtable();
		hs.put("100", "Red");
		hs.put("123", "Green");
		hs.put("342", "Maroon");
		hs.put("178", "Black");
		hs.put("146", "Blue");
		hs.put("159", "Pink");
		hs.put("196", "White");
		/*
		 * hs.put(null,null); 
		 * hs.put("132",null);
		 * It shows the nul pointer exception because hash Table doesn't allow null
		 */
		System.out.println(hs);
		
		Enumeration e=hs.elements();
		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}

	}

}
