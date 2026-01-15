//Q16. Write a java program to find a minimum between three numbers. 

import java.util.*;
public class MinNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number");
		int num2=sc.nextInt();
		
		System.out.println("Enter third number");
		int num3=sc.nextInt();
		
		int min;
		
		if(num1<num2  && num1<num3)
		{
		min=num1;
		}
		else if(num2<num3  && num2<num1)
		{
		min=num2;
		}
		else
		{
		min=num3;
		}
		System.out.println("Manimum number is" +min);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MinNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MinNumber
Enter first number
54
Enter second number
34
Enter third number
33
Manimum number is33