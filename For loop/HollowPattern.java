
public class HollowPattern
{
	public static void main(String [] x)
	{
		for(int i=1;i<=6;i++)
		{
			for(int j=1; j<=11;j++)
			{
				if(j==7-i || j==5+i || i==6)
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

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java HollowPattern.java
     *
    * *
   *   *
  *     *
 *       *
***********