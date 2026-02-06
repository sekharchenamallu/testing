import java.util.Scanner;
public class Quadratic_equation
{
public static void main(String[] args)
{
int a = Integer.parseInt(args[0]);
int b = Integer.parseInt(args[1]);
int c = Integer.parseInt(args[3]);
double sq = Math.sqrt(b*b-4*a*c);
double root1 = (-b+sq)/(2*a);
double root2 = (-b-sq)/(2*a);
System.out.println("First root is:" + root1);
System.out.println("Second root  is:" +root2);
}
}