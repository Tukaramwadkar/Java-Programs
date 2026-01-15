

public  class Pattern11
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1, a=65; j<=5; j++)
			{
				if(i<=j)
				{
					System.out.print(" " +(char)a++);
				}
				
			}
			System.out.println();
		}
	}
}


/*

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java Pattern11
 A B C D E
 A B C D
 A B C
 A B
 A
 
 */