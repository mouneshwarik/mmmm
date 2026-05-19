import java.util.*;
class Area
{
int length;
int breadth;
public Area()
{
this.length=20;
this.breadth=10;
}
public Area(int l,int b)
{
length=l;
breadth=b;
}
public int getArea()
{
return length*breadth;
}
public int getPerimeter()
{
return 2*(length+breadth);
}
}
class Consover
{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
int l,b;
System.out.println("\t\t CONSTRUCTOR OVERLOADING");
System.out.println("\t\t ----------- -----------");
System.out.println("\t\t Enter the Length:");
l=s.nextInt();
System.out.println(l);
System.out.println("\t\t Enter the Breadth:");
b=s.nextInt();
System.out.println(b);
Area a1=new Area(l,b);
Area a2=new Area(l,b);
System.out.println("\t\t Area of Rectangle:"+a1.getArea());
System.out.println("\t\t Area of Rectangle:"+a2.getArea());
System.out.println("\t\t Perimeter of Rectangle:"+a1.getPerimeter());
System.out.println("\t\t Perimeter of Rectangle:"+a2.getPerimeter());
}
}












