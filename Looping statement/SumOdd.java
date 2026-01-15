//sum of odd numbers


import java.util.*;
public class SumOdd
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
			i=i+2;
		}
		System.out.println(sum);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac SumOdd.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java SumOdd
Enter number here
9
25