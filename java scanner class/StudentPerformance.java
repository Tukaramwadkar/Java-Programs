import java.util.*;

public class StudentPerformance
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student score:");
		int score=sc.nextInt();
		
		String result=(score>=90)? "Excellent":
					  (score>=75)? "Good":
					  (score>=50)? "Average":
					  "Poor";
		System.out.println("Performance:" +result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac StudentPerformance.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java StudentPerformance
Enter Student score:
67
Performance:Average

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java StudentPerformance
Enter Student score:
98
Performance:Excellent

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java StudentPerformance
Enter Student score:
34
Performance:Poor