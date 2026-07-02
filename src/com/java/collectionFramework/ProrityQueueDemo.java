package com.java.collectionFramework;

import java.util.PriorityQueue;

public class ProrityQueueDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue pq=new PriorityQueue();
		pq.add("Red");
		pq.add("Blue");
		pq.add("Pink");
		pq.add("Yellow");
		pq.add("Violate");
		pq.add("Red");
		/*
		 * pq.add(null);
		 * It throws null pointer exception
		 * pq.add(100);
		 * It throws class cast exception
		 * Hash Table doesn't allow null, heterogeneous
		 * It doesn't allow duplicates
		 */
		System.out.println(pq);//Data displays in the natural sorted order based on hash code

	}

}
