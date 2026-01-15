

public class CharPattern
{
	public static void main(String [] x)
	{
		for(int i=1; i<=5; i++)
		{
			char ch='A';
			for(int j=1; j<=2*i-1; j++)
			{
				System.out.print(ch+ " ");
			    if(j<i)
				{
					ch++;
				}
				else
				{
					ch--;
				}
			
			}
			System.out.println();
		}
	}
}

/* 
C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>javac CharPattern.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\For loop>java CharPattern
A
A B A
A B C B A
A B C D C B A
A B C D E D C B A */