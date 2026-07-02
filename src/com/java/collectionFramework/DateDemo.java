package com.java.collectionFramework;

import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date d1=new Date();
		System.out.println(d1);
		/*
		 *Date d2=new Date(2026,5,01);
		 * System.out.println(d2);
		 * //It is only not deprecated, remaining all are deprecated
		//To overcome from simple date format was introduced
		 */ 
		System.out.println(d1.getYear());
		System.out.println(d1.getDate());
		System.out.println(d1.getDay());

	}

}
