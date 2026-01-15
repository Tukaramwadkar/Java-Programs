

public  class Pattern12
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=1, a=65; j<=5; j++)
			{
				if(i<=j && i%2!=0)
				{
					System.out.printf("%c" ,(char)a++);
				}
				else if(i%2==0 && i<=j)
				{
					System.out.printf("%c",(char)(a+32),a++);
				}
			}
			System.out.println();
		}
	}
}

/*
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java Pattern12
ABCDE
abcd
ABC
ab
A

*/