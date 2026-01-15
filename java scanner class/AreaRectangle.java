import java.util.*;
public class AreaRectangle
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter length:");
		int length=scanner.nextInt();
		
		System.out.println("Enter breadth:");
		int breadth=scanner.nextInt();
		
		 int Area= length*breadth;
		
		System.out.println("Area of Rectangle are" +Area);
	}
}