//print all Acsii value

import java.util.*;
public class AllAcsiiNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter character here");
		char i =sc.next().charAt(0);
		
		while (i<=127)
		{
			System.out.println(i+ "=" +(int)i);
			i++;
		}
	}
}
		