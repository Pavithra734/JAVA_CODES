package com.java.collectionFramework;

import java.util.Comparator;

public class IDComparator implements Comparator<Employee>{
	
	@Override
	public int compare(Employee o1, Employee o2) {
		
		return Integer.compare(o1.getEmpID(), o2.getEmpID());
	}

}
