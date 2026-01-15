//triangle is valid or not

public class TriangleisValidorNot
{
	public static void main(String [] x)
	{
		int a=5, b=6, c=7;
		
		
		if(a+b>c && a+c>b && b+c>a)
		{
			System.out.println("triangle is valid");
		}
		else
		{
			System.out.println("triangle is not valid");
		}
	}
}