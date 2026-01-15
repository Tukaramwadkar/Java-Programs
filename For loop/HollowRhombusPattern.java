//Hollow Rhombus

public class HollowRhombusPattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=7; j++)
			{
				if(i==1 && j>=4 || i==4 &&(j>=1 && j<=4))
				{
					System.out.print("*");
				}
				else if(i==2 || i==3)
				{
					if(j==5-i || j==8-i)
					{
						System.out.print("*");
					}
					else
					{
						System.out.print(" ");
					}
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
// C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java HollowRhombusPattern
   ****
  *  *
 *  *
****