//print reverse number of a number

import java.util.*;
public class ReverseNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int rev=0;
		while(num!=0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.println(rev);
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java ReverseNumber
Enter number here
456778
877654