// Q16.Write a java program to accept the height of a person in centimeters 
//and categorize the person according to their height. 



import java.util.*;
public class MeasureHeight
{
	public static void main (String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter height here");
		int height=sc.nextInt();
		
		if(height<150)
		{
		System.out.println("Dwarf");
		}
		else if(height<165)
		{
		System.out.println("Average height");
		}
		else if(height<195)
		{
		System.out.println("Tall");
		}
		else
		{
		System.out.println("Abnormally Tall");
		}
	}
	
		
		
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MeasureHeight.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MeasureHeight
Enter height here
190
Tall