//WAP to print the triangle is equilateral, isoclene, or scalen
import java.util.*;
public class TriangleFeature
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Side of triangle");
		int a=sc.nextInt();
		
		System.out.println("Enter second  Side of triangle");
		int b=sc.nextInt();
		
		System.out.println("Enter third Side of triangle");
		int c=sc.nextInt();
		
		
		if(side1+siddddde2>side3 && side1+side3>side2 && side2+side2>side1)
		{
			if(side1==side2 && side2==side3)
			{
			System.out.println("Equilateral triangle");
			}
			else if (side1==side2 || side1==side3 || side2==side3)
			{
			System.out.println("Isosceles Traingle");
			}
			else
			{
			System.out.println("Scalene Traingle");
			}
		else
		{
		System.out.println("Invalid Traingle");
		}
		}
	}
}