package com.java.collectionFramework;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack s1=new Stack();
		s1.push("Red");
		s1.push("Maroon");
		s1.push("Green");
		s1.push("White");
		s1.push("Black");
		System.out.println(s1);
		while(!s1.isEmpty())
		{
			System.out.println(s1.pop());
		}

	}

}
