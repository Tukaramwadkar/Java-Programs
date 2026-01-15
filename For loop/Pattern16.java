

public class Pattern16
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=9; j++)
			{
				if(j<=6-i || j>=4+i)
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


/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac Pattern16.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java Pattern16
*********
**** ****
***   ***
**     **
*       * */