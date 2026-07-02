package com.java.collectionFramework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap hs=new HashMap();
		hs.put(10,"Red");
		hs.put(20,"Blue");
		hs.put(30,"Green");
		hs.put(40,"White");
		hs.put(50,"Black");
		hs.put(50,"Maroon");
		System.out.println(hs);
		
		hs.put(null, null);
		hs.put("500", 100);
		/* It is not possible
		 * If we place the generics
		 */
		System.out.println(hs);
		
		Collection cs=hs.values();
		System.out.println("The values are "+cs);
		Set s1=hs.keySet();
		System.out.println("The keys are "+s1);

	}

}
