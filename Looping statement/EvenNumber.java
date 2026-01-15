//print all even number between (1-100) using while loop

import java.util.*;
public class EvenNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		int n=100;
		int i=2;
		while(i<=n)
		{
			System.out.println(i);
			i=i+2;
		}
	}
}