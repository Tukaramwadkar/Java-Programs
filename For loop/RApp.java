

public class RApp
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=2*i-1; j++)
			{
				if(j<i)
				{
					System.out.print(j+ " ");
				}
				else
				{
					System.out.print((2*i-j)+" ");
				}
			}
			System.out.println();
		}
	}
}


C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java RApp.java
1
1 2 1
1 2 3 2 1
1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1
