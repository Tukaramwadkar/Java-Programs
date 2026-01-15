//Solid Half Daimond

public class SolidHalfDaimond
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=4; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java SolidHalfDaimond.java
*
**
***
****
*****
****
***
**
*
