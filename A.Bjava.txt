class A
{
  double l;
  double w;
  double area()
	{
	return l*w;
	}
  }
class B
       {
	public static void main(String args[])
	{
	  A A1=new A();
	  A1.l=20.5;
	  A1.w=3.6;
	  System.out.println("the area is"+A1.area());

	   }
	}