import java.util.*;
public class TraingleTypes1
{
	public static void main(String []x )
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter first side");
		int a=scanner.nextInt();
		
		System.out.println("Enter second side");
		int b=scanner.nextInt();
		
		System.out.println("Enter Third side");
		int c=scanner.nextInt();
		
		String result=(a==b && b==c && c==a)? "Traingle is Equilateral" :
						(a==b || b==c || a==c)? "Traingle is Isosceles":
						"Traingle is Scalene";
						
		System.out.println(result);
	}
}
