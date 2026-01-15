//Q28. Write a java program to find all roots of a quadratic equation using if else.
// How to find all roots of a quadratic equation using if else in java programming. 
  
//Example 
//Input a: 8 ,  b: -4 , c: -2 
//Output Root1: 0.80 
//Root2: -0.30 


import java.util.*;
public class QuadraticEquation
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of a ");
		int a=sc.nextInt();
		
		System.out.println("Enter value of b ");
		int b=sc.nextInt();
		
		System.out.println("Enter value of c ");
		int c=sc.nextInt();
		
		int y=b*b-4*a*c;
		
		if(y>=0)
		{
		double x1=(-b+Math.sqrt(y))/(2.0*a);
		double x2=(-b-Math.sqrt(y))/(2.0*a);
		
		System.out.println("value of x1:" +x1);
		System.out.println("value of x2:"  +x2);
		}
		else
		{
		System.out.println("Roots are imaginary");
		}
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java QuadraticEquation
Enter value of a
1
Enter value of b
-5
Enter value of c
6
value of x1:3.0
value of x2:2.0

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java QuadraticEquation
Enter value of a
1
Enter value of b
-4
Enter value of c
4
value of x1:2.0
value of x2:2.0