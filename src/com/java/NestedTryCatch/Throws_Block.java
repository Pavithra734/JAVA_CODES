package com.java.NestedTryCatch;

public class Throws_Block {
	char ch;
	public void readCharacter() throws Exception
	{
		ch=(char)System.in.read();
		System.out.println("The given character is "+ch);
	}

} 
