import java.util.*;

public class BmiCal
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		
		System.out.println ("Enter your weight in kilogram");
		double weight=scanner.nextDouble();
		
		System.out.println("Enter your height in meters:");
		double height=scanner.nextDouble();
		
		double bmi=weight/(height*height);
		
		System.out.println("Your bmi is:" + bmi);
		
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program>javac BmiCal.java

C:\Users\Tukaram Wadkar\Desktop\Java program>java BmiCal
Enter your weight in kilogram
40
Enter your height in meters:
1.9
Your bmi is:11.0803324099723