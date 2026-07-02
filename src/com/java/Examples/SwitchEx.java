import java.util.Scanner;
class SwitchEx
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
n=sc.nextInt();
switch(n)
{
case 1 : 
{
System.out.println("0ne");
break;
}
case 2 : 
{
System.out.println("Two");
break;
}
case 3 : 
{
System.out.println("Three");
break;
}
default : 
{
System.out.println("Others");
}
}
}
}