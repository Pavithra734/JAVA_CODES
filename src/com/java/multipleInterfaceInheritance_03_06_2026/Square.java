package com.java.multipleInterfaceInheritance_03_06_2026;

public interface Square {
	int side=10;//public static final
	void areaS();//public string
	default void perimeter()
	{
		System.out.println("Default method from Square Interface");
	}

}
