//Q12. Write a java program to read the age of a candidate and determine whether 
//he is eligible to cast his/her own vote. 

import java.util.*;
public class EligibleVote
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age here");
		int Age=sc.nextInt();
		
		
		if(Age>=18)
		{
		System.out.println("Eligible to Vote");
		}
		else
		{
		System.out.println("Not Eligible to Vote");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac EligibleVote.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EligibleVote
Enter Age here
34
Eligible to Vote

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EligibleVote
Enter Age here
18
Eligible to Vote

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EligibleVote
Enter Age here
12
Not Eligible to Vote