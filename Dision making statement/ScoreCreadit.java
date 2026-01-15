//Q19. Given a score out of 100, print Excellent (≥90), Good (≥75), Average (≥50),
// Poor (< 50) — using nested ternary operators. 


import java.util.*;
public class ScoreCreadit
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter score here");
		int score=sc.nextInt();
		
		String result=(score>=90)? "Excellent":
					   (score>=75)? "Good":
					   (score>=50)? "Average":
					   "poor";
		
		System.out.println("Result:"   +result);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac ScoreCreadit.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java ScoreCreadit
Enter score here
50
ResultAverage

