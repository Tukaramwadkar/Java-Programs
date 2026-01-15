//Hollow Number Half pyramid

public class HollowNumberHalfPyramid
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=5; j++)
			{
				if(i==1 || j==1 || j==6-i)
				{
					System.out.print(j+"");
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

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java HollowNumberHalfPyramid
12345
1  4
1 3
12
1