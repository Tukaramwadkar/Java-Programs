import java.util.*;
public class AreaEquiTriangle
{
	public static void main(String [] x)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter side");
		double a=scanner.nextDouble();
		
		double A=(Math.sqrt (3)/4) * (a*a);
		
		System.out.println("Area of Equilateral traingle is" +A);
	}
}
		