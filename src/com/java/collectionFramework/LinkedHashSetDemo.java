package com.java.collectionFramework;

import java.util.LinkedHashSet;
import java.util.Iterator;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet<Product> hs=new LinkedHashSet<>();//Capacity=16  Load Factor=0.75
		hs.add(new Product(100,"Shirts",120.34f));
		hs.add(new Product(101,"Jeans",189.34f));
		hs.add(new Product(102,"Trousers",190.43f));
		hs.add(new Product(103,"Kurthas",324.42f));
		hs.add(new Product(100,"TShirts",246.64f));
		System.out.println(hs.add(new Product(100,"Shirts",120.34f)));
		System.out.println(hs.add(null));
		System.out.println(hs.add(null));//HashSet takes only one null value
		System.out.println(hs);
		
		Iterator<Product> it=hs.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}

	}

}
