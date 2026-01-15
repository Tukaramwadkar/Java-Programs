import java.util.*;
public class CircleAreaCircum
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter radius here:");
		float radius=scanner.nextFloat();
		
		float daimeter=(float)2*radius;
		double circumference=(double)2*3.14*radius;
		float area= (float)3.14*radius*radius;
		
		System.out.println("Diameter of circle is" +daimeter);
		System.out.println("Circumference of circle is" +circumference);
		System.out.println("Area of circle is" +area);
	}
}