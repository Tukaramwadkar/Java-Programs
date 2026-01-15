

public class NumberPyramid
{
	public static void main(String [] x)
	{
		int n=0;
		for(int i=1; i<=5; i++)
		{
			n=i;
			for(int j=1; j<=9; j++)
			{
				if(j>=6-i && j<=4+i)
				{
					System.out.print(n);
					if(j<5)
					{
						n++;
					}
					else
					{
						n--;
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

//C:\Users\Tukaram Wadkar\Desktop\Java program\For loop>java NumberPyramid.java
    1
   232
  34543
 4567654
567898765