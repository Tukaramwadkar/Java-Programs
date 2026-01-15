import java.util.*;
public class FindQuadrant
{
	public static void main(String[] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first co-ordinate");
		double X=sc.nextDouble();
		
		System.out.println("Enter second  co-ordinate");
		double Y=sc.nextDouble();
		
		String result=(X==0 && Y==0)? "Axis"
					  :(X>0 && Y>0)?  "I quadrant"
					  :(X<0 && Y>0)? "II quadrant"
					  :(X<0 && Y<0)?  "III quadrant"
					  :" IV quadrant";
					  
		System.out.println(result);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>javac FindQuadrant.java

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindQuadrant
Enter first co-ordinate
6
Enter second  co-ordinate
1.3
I quadrant

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindQuadrant
Enter first co-ordinate
-2.8
Enter second  co-ordinate
5
II quadrant

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindQuadrant
Enter first co-ordinate
-4.7
Enter second  co-ordinate
-7.9
III quadrant

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java FindQuadrant
Enter first co-ordinate
9
					  