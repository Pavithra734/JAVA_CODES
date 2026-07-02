package com.java.Serialization_Deserialization;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileInputStream fis=new FileInputStream("src/sample.txt");
			ObjectInputStream ois=new ObjectInputStream(fis);
			Employee e1=(Employee)ois.readObject();
			System.out.println(e1);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}

}
