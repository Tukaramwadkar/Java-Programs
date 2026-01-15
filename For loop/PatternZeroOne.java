


public class PatternZeroOne
{
	public static void main(String [] x)
	{
		
		int num=1;
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				int sum=i+j;
				if(sum%2==0)
				{
					System.out.print("1");
				}
				else
				{
					System.out.print("0");
				}
			}
			System.out.println();
		}
	}
}
		
//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java PatternZeroOne.java
1
01
101
0101
10101