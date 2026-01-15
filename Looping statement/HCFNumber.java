//wriet program to check HCF of two number

import java.util.*;
public class HCFNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number");
		int a=sc.nextInt();
		
		System.out.println("enter second number");
		int b=sc.nextInt();
		
		
		while(b!=0)
		{
			int temp=b;
			b=a%b;
			a=temp;
		}
		System.out.println(a);
	}
}