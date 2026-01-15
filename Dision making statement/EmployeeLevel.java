//Q57. Write a program to input an employee level (1-3) and display the salary range: 
//●	1: Junior (20,000 - 30,000) 
//●	2: Mid (31,000 - 50,000) 
//●	3: Senior (51,000 - 80,000) 
//Explanation: 
// Use switch on the level number and print the salary range. 

import java.util.*;
public class EmployeeLevel
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee level(1-3)");
		int level=sc.nextInt();
		
		switch(level)
		{
		case 1:
			System.out.println("Junior(20,000-30,000)");
			break;
		case 2:
			System.out.println("mid(31,000-50,000)");
			break;
		case 3:
			System.out.println("Senior(51,000-80,000)");
			break;
		default:
			System.out.println("Invalid level");
		}
	}
}
			
			
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac EmployeeLevel.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EmployeeLevel
Enter employee level(1-3)
2
mid(31,000-50,000)

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EmployeeLevel
Enter employee level(1-3)
1
Junior(20,000-30,000)

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java EmployeeLevel
Enter employee level(1-3)
3
Senior(51,000-80,000)