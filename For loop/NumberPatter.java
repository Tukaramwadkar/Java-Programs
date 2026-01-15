

public class NumberPatter
{
	public static void main(String [] x)
	{
	
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(j<=i)
				{
					System.out.print(j);
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}
}

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java NumberPatter.java
1
12
123
1234
12345