//Q18. Given a student’s score, print Pass if it’s 40 or above, otherwise print Fail. 

import java.util.*;
public class StudentScore
{
	public static void main (String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter score here");
		int score=sc.nextInt();
		
		if (score>=40)
		{
		System.out.println("pass");
		}
		else
		{
		System.out.println("fail");
		}
	}
}
		


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac StudentScore.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java StudentScore
Enter score here
45
pass

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java StudentScore
Enter score here
23
fail