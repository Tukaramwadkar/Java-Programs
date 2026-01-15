//Q38. Check whether a student is eligible for scholarship: 
  
//    Attendance >= 75% and marks >= 80** 
//    Input: Attendance %, marks 
//   Logic: if-else 
//    Output: Eligible or not. 


import java.util.*;
public class EligibleInScolarship
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Attendance here in %:");
		int attendance=sc.nextInt();
		
		System.out.println("Enter marks here:");
		int marks=sc.nextInt();
		
		
		if(attendance>=75 && marks>=80)
		{
		System.out.println("Eligible for scolarship");
		}
		else
		{
		System.out.println("Not Eligible for Scolarship");
		}
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac EligibleInScolarship.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EligibleInScolarship
Enter Attendance here in %:
76
Enter marks here:
87
Eligible for scolarship
