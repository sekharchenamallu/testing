import java.util.*;
import java.io.*;
interface A
	{
	 void display();
	 default void display1();
		{
		system.out.println("default method");
		}
	}
class c implement A
{
void display()
	{
	system.out.println("interface A");
	}
public static void main(string[]args)
	{
	c c1=new (c);
	c1.display();
	c1.display();
	}
}