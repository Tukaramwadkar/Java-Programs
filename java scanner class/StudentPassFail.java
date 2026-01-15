import java.util.*;

public class StudentPassFail
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student score:");
		int score=sc.nextInt();
		
		String result=(score>=40)? ("Student is pass")
					   :"Student is fail";
					   
		System.out.println(result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java StudentPassFail
Enter Student score:
44
Student is pass

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java StudentPassFail
Enter Student score:
23
Student is fail