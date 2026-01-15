import java.util.*;
public class MarkPercentage
{
	public static void main(String []x)
	{
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter marks of first subject:");
		int M=scanner.nextInt();
		
		System.out.println("Enter marks of Second  subject:");
		int H=scanner.nextInt();
		
		System.out.println("Enter marks of third subject:");
		int E=scanner.nextInt();
		
		System.out.println("Enter marks of fourth subject:");
		int S=scanner.nextInt();
		
		System.out.println("Enter marks of fifth subject:");
		int G=scanner.nextInt();
		
		double TotalMarks=(double)M+H+E+S+G;
		double Percentage =TotalMarks/500*100;
		
		System.out.println("Total Marks are" +TotalMarks);
		System.out.println("Percentage are" +Percentage);
	}
}