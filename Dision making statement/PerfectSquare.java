//Q20. Given a number, print Perfect Square if its square root is an integer, 
//otherwise Not Perfect Square — using ternary operators. 


import java.util.*;
public class   PerfectSquare
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number  here");
		int score=sc.nextInt();
		
		double sqrt=Math.sqrt(score);
		String result=(sqrt==(int) sqrt)? "Perfect Square":"Not perfect Square";
		
		System.out.println(result);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac PerfectSquare.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java PerfectSquare
Enter number  here
4
Perfect Square

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java PerfectSquare
Enter number  here
49
Perfect Square

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java PerfectSquare
Enter number  here
50
Not perfect Square
