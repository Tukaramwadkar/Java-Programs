//Q27. Write a java program to input marks of five subjects Physics, Chemistry, Biology, 
//Mathematics and Computer, calculate percentage and grade according to given conditions: 
// percentage >= 90% : Grade A 
//percentage >= 80% : Grade B
//percentage >= 70% : Grade C   
// percentage >= 60% : Grade D
//percentage >= 40% : Grade E    
//percentage < 40% : Grade F  
  


import java.util.*;
public class MarksandGrade
{
	public static void main (String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks of physics here");
		int physics=sc.nextInt();
		
		System.out.println("Enter marks of Chemistry here");
		int Chemistry=sc.nextInt();
		
		System.out.println("Enter marks of Biology here");
		int Biology=sc.nextInt();
		
		System.out.println("Enter marks of Mathematics here");
		int mathematics=sc.nextInt();
		
		System.out.println("Enter marks of computer here");
		int computer=sc.nextInt();
		
		int total=physics+Chemistry+Biology+mathematics+computer;
		double percentage=(total/5.0);
		
		System.out.println("Percentage:" +percentage+ "%");
		
		if(percentage>=90)
		{
		System.out.println("Grade is A");
		}
		else if(percentage>=80)
		{
		System.out.println("Grade is B");
		}
		else if(percentage>=70)
		{
		System.out.println("Grade is c");
		}
		else if (percentage>=60)
		{
		System.out.println("Grade is D");
		}
		else if(percentage>=40)
		{
		System.out.println("Grade is E");
		}
		else
		{
		System.out.println("Grade F");
		}
		
	}
}
		