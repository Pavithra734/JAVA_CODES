import java.util.Scanner;
class IfElseExample
{
public static void main(String args[])
{

Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num != 0)
{
System.out.println("Value is not zero" + num);
}
else
{
System.out.println("Value is zero");
}
}
}