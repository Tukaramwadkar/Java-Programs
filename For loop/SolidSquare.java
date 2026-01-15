

public class SolidSquare
{
	public static void main(String [] x)
	{
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(i==1 || j==1 || i==4 || j==5)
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

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java SolidSquare.java
*****
*   *
*   *
*****