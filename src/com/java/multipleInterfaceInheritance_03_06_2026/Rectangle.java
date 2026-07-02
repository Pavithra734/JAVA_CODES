package com.java.multipleInterfaceInheritance_03_06_2026;

public interface Rectangle {
	int len=10,bre=20;
	void areaR();
	default void perimeter()
	{
		System.out.println("Default method from Rectangle Interface");
	}

}
