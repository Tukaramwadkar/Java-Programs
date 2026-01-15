


public class RightHollowPattern
{
	public static void main (String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(j==1 || i==5 || i==j)
				{
					System.out.print(j);
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println(" ");
		}
	}
}

// C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java RightHollowPattern.java
1
12
1 3
1  4
12345
