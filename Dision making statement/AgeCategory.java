//Q35. Check if a person is a child, teenager, adult, or senior based on age. 
  
//    Input: Age 
 //   Logic: if-else if 
  //  Output: Age category. 


import java.util.*;
public class AgeCategory
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age here");
		int Age=sc.nextInt();
		
		
		if(Age>=0 && Age<=12)
		{
		System.out.println("Child");
		}
		else if(Age>=13 && Age<=19)
		{
		System.out.println("teenager");
		}
		else if (Age>=20 && Age<=59)
		{
		System.out.println("adult");
		}
		else if(Age>=60)
		{
		System.out.println("senior");
		}
		else
		{
		System.out.println("Invalid age entered");
		}
	}
}



//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac AgeCategory.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java AgeCategory
Enter Age here
45
adult

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java AgeCategory
Enter Age here
67
senior