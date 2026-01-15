


public class Pattern14
{
	public static void main(String [] x)
	{
		for(int i=1; i<=9; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if((i>=j && i<=5) || (j<=10-i && i>5))
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}



/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac Pattern14.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java Pattern14
*
**
***
****
*****
****
***
**
* */