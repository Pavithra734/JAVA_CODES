package com.java.Serialization_Deserialization;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			FileOutputStream fos=new FileOutputStream("src/sample.txt");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			Employee e1=Employee.getValues();
			oos.writeObject(e1);
			System.out.println(e1);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
