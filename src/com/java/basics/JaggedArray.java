package com.java.codegnan;
import java.util.Scanner;
public class JaggedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int [][]num=new int[3][];
		
		num[0]=new int[3];
		num[1]=new int[2];
		num[2]=new int[3];
		
		num[0][0]=10;
		num[0][1]=20;
		num[0][2]=30;
		
		num[1][0]=40;
		num[1][1]=50;
		
		num[2][0]=60;
		num[2][1]=70;
		num[2][2]=80;
		
		for(int i=0;i<num.length;i++)
		{
			for(int j=0;j<num[i].length;j++)
			{
				System.out.print(num[i][j]);
				System.out.print(" ");
			}
			System.out.println(" ");
		}		
	}

}
