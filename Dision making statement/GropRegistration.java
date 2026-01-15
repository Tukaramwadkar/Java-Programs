//Q49. There is a group of NN friends who wish to enroll in a course together. 
//The course has a maximum capacity 
//of MM students that can register for it. If there are KK other students who have 
//already enrolled in the course, determine if it will still be possible for all the
// NN friends to do so or not. 


import java.util.*;
public class GropRegistration
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter count of group");
		int N=sc.nextInt();
		
		System.out.println("Enter capacity of course");
		int M=sc.nextInt();
		
		System.out.println("Enter already enrolled student");
		int K=sc.nextInt();
		
		if(N+K<=M)
		{
		System.out.println("Yes");
		}
		else
		{
		System.out.println("No");
		}
	}
}

//output

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac GropRegistration.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GropRegistration
Enter count of group
4
Enter capacity of course
15
Enter already enrolled student
12
No

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java GropRegistration
Enter count of group
3
Enter capacity of course
20
Enter already enrolled student
3
Yes