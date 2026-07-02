package com.java.collectionFramework;

import java.util.ArrayDeque;

public class ArrayDequeueDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque ad=new ArrayDeque();
		ad.addFirst(100);
		ad.addLast("Red");
		ad.add("1000");
		ad.addFirst(273);
		ad.add("Green");
		System.out.println(ad);
	}

}
