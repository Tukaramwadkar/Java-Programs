//print even number from 2-20

import java.util.*;
public class PrintEven
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		
		int i=2;
		while(i<=20)
		{
			System.out.println(i);
			i=i+2;
		}
	}
}