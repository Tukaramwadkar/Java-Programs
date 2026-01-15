/*
3
44
555
6666
555
44
3
*/


public class NumberHalfDaimond
{
	public static void main(String [] x)
	{
		for(int i=3; i<=6; i++)
		{
			for(int j=1; j<=i-2; j++);
			{
				System.out.print(i+ " ");
				
			}
			System.out.println();
		}
		for(int i=5; i>=3; i--)                
		{
			for(int j=1; j<=i-2; j++)
			{
				System.out.print(i);
			}
			System.out.println();
		}
	}
}
			