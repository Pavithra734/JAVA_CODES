import java.util.Scanner;
class Conversion
{
public static void main(String args[])
{
int a,b;
Scanner sc=new Scanner(System.in);
System.out.println("Value of A : ");
a=sc.nextInt();
System.out.println("Value of B : ");
b=sc.nextInt();
double sum1=a+b;//widening
System.out.println("Widening "+sum1);
byte sum2=(byte)(a+b);//Narrowing
System.out.println("Narrow "+sum2);
}
}