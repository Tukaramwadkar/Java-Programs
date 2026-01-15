//8. Write a program to print numbers from 1 to n using recursion.

public class PrintApp
{
	public static void main(String [] x)
	{
		int num=1;
		int n=10;
		printNum(num,n);
		
	}
	static void printNum(int num,int n)
	{
		if(num>n)
		{
			return;
		}
		System.out.print(num+ " ");
		printNum(num+1,n);
	}
}