package com.java.collectionFramework;

import java.util.Collection;
import java.util.TreeMap;
import java.util.Set;

public class TreeMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap hs=new TreeMap();
		hs.put(10,"Red");
		hs.put(30,"Blue");
		hs.put(40,"Green");
		hs.put(20,"White");
		hs.put(50,"Black");
		hs.put(50,"Maroon");
		System.out.println(hs);
		/*
		 * In Tree Map
		 * Keys doesn't store duplicates, null values and heterogeneous
		 * If we try to insert all those in keys it throws the exception
		 * But in values we can store all
		hs.put(null, null);
		*/
		System.out.println(hs);
		
		Collection cs=hs.values();
		System.out.println("The values are "+cs);
		Set s1=hs.keySet();
		System.out.println("The keys are "+s1);

	}

}
