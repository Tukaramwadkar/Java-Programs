// check trianglr type

public class CheckTriangleType
{
	public static void main(String [] x)
	{
		int a=6, b=6, c=6;
		
		
		if(a==b &&  b==c && c==a)
		{
			System.out.println("triangle is Equilateral triangle");
		}
		else if(a==b || b==c || c==a)
		{
			System.out.println("triangle is Isoscel triangle ");
		}
		else
		{
			System.out.println("triangle is scalene");
		}
	}
}