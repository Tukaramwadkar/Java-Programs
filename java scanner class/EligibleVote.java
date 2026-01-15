import java.util.*;
public class EligibleVote
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age here");
		int Age=sc.nextInt();
		
		String result=(Age>18)? "Eligible to Vote":
					   "Not Eligible to vote";
					   
		System.out.println(result);
	}
}

//C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac EligibleVote.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java EligibleVote
Enter Age here
23
Eligible to Vote

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java EligibleVote
Enter Age here
12
Not Eligible to vote