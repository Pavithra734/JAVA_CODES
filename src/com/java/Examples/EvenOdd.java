import java.util.Scanner;
class EvenOdd
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(((num/2)*2)==num)
{
System.out.println("Number is even: "+num);
}
else
{
System.out.println("Number is odd : "+num);
}
}
}