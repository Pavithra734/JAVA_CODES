package com.java.iostream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
public class ByteArrayDEmo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			byte[] b1= {65,66,68,12,64,1,25,56,34,127};
			
			ByteArrayInputStream b=new ByteArrayInputStream(b1);
			//ByteArrayInputStream b=new ByteArrayInputStream(b1,3,5); 
			/*
			 * Where 3 is the byte Byte position.
			 * 5 in the number of bytes from the byte position.
			 */
			ByteArrayOutputStream b2=new ByteArrayOutputStream();
			int n;
			while((n=b.read())!=-1)
			{
				//System.out.println((char)n);
				b2.write(n);
				
			}
			System.out.println(b2);
			b.close();
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
