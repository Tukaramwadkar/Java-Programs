

public class InvertedNumber
{
	public static void main(String [] x)
	{
		for(int i=5; i>=1; i--)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print(j);
			}
			System.out.println();
		}
		
	}
}


C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java InvertedNumber.java
12345
1234
123
12
1