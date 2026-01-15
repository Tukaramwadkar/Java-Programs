//find sum of all natural number (1-n)

import java.util.*;
public class SumNatural
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int n=sc.nextInt();
		int sum=0;
		int i=1;
		while(i<=n)
		{
			sum=sum+i;
			i++;
		}
		System.out.println(sum);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac SumNatural.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java SumNatural
Enter number here
10
55