



public class PatternNumber1
{
	public static void main(String [] x)
	{
		
		int num=1;
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=i; j++)
			{
				System.out.print(num+" ");
				num++;
			}
			System.out.println();
		}
	}
}

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java PatternNumber1.java
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15