// Q48. To access CRED programs, one needs to have a credit score of 750750 or more. 
//Given that the present credit score is XX, determine if one can access CRED programs 
//or not. 
//If it is possible to access CRED programs, output \text{YES}YES, otherwise output
//\text{NO}NO. 
//Input Format 
//The first and only line of input contains a single integer XX, the credit score. 


import java.util.*;
public class CreditScore
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your credit score");
		int score=sc.nextInt();
	
		if(score>=750)
		{
		System.out.println("yes");
		}
		else
		{
		System.out.println("No");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CreditScore.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CreditScore
Enter your credit score
345
No

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CreditScore
Enter your credit score
800
yes