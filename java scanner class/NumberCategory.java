import java.util.*;
public class NumberCategory
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		String result=(num%2==0  && num%3==0)? "Even and divisible by 3"
					   :(num%2==0)? "Even"
					   :(num%3==0)? "Div by 3"
					   : "None";
					   
		System.out.println( " The Number is "   +result);
	}
}
					   
		
		
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java NumberCategory
Enter number here
45
 The Number is Div by 3