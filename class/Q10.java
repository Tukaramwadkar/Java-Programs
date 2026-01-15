/*
10. Find the Area of a Circle 
● Create a class CircleArea with a method findArea that calculates the 
area given the radius.
*/

import java.util.*;

class CircleArea
{
	void findArea(double radius)
	{
		double area=3.14*radius*radius;
		System.out.println("The area of circle is " +area);
	}
}
public class Q10
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius ");
		double radius=sc.nextDouble();
		
		CircleArea s1=new CircleArea();
		s1.findArea(radius);
	}
}
		