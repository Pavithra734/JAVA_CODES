import com.java.basics.Shape;
class Rectangle extends Shape
{
Rectangle()
{
System.out.println("Sub Class Constructor from Rectangle from Rectangle Class");
}
void area()
{
int res=len*bre;
System.out.println("The value of res is "+res);
}
}

class Shape_Main {
    public static void main(String args[]) {

        Shape s1 = new Shape();
	Rectangle r1=new Rectangle();

        s1.display();
    }
}