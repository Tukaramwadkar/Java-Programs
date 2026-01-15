//sum of all even number between (1-n)

import java.util.*;
public class SumEven
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int n=sc.nextInt();
		int sum=0;
		int i=2;
		while(i<=n)
		{
			sum=sum+i;
			i=i+2;
		}
		System.out.println(sum);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac SumEven.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java SumEven
Enter number here
10
30