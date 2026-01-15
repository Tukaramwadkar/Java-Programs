// check number is perfect number
import java.util.*;
public class PerfectNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int sum=0;
		int i=1;
		while(i<num)
		{
			if(num%i==0)
			{
				sum+=i;
			}
			i++;
		}
		
		if(sum==num)
		{
			System.out.println(num+ "is a perfect number");
		}
		elsez
		{
			System.out.println(num+ "is a not perfect number");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>javac PerfectNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PerfectNumber
Enter number here
3
3is a not perfect number

C:\Users\Tukaram Wadkar\Desktop\Java program\Looping statement>java PerfectNumber
Enter number here
28
28is a perfect number