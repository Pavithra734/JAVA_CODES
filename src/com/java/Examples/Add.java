import java.util.Scanner;
class Add
{
public static void main(String args[])
{
int a,b;

Scanner sc = new Scanner(System.in);
System.out.println("Value of a : ");
a=sc.nextInt();
System.out.println("Value of b : ");
b=sc.nextInt();
int c=a+b;
System.out.println("Value of c : "+c);
}
}