package com.java.collectionFramework;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormatDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date date=new Date();
		System.out.println(date);
		DateFormat d1=DateFormat.getInstance();//Interface
		System.out.println(d1.format(date));
		
		String str="July 20 2026, 23:45:54";
		Date d2=new Date(str);
		System.out.println(d2);//Long fromat
		
		DateFormat d3=DateFormat.getDateInstance(DateFormat.SHORT);
		System.out.println(d3.format(d2));//Short format
		
		/*
		 * Thu Jul 02 16:22:13 IST 2026 --> LONG FORMAT
		 * 02/07/26, 4:22 pm --> SHORT FORMAT
		 */
		
		//To convert the date into particular date format we use SimpleDateFormat
		SimpleDateFormat simple=new SimpleDateFormat("dd/MM/YY,HH:MM:ss"); //Sub Class to DATE_FORMAT_CLASS
		System.out.println(simple.format(date));
		
	}

}
