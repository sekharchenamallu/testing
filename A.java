import java.util.*;
import java.io.*;

class A
{
  double l;
  double w;
  double area()
	{
	double area = l*w;
	 System.out.println("the area is"+(l*w));
	return area;
	}
	public static void main(String args[])
	{
	  A A1=new A();
	  A1.l=20.5;
	  A1.w=3.6;
	  A1.area();
	   }
	}