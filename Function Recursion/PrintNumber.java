// 7. Write a program to print numbers from n down to 1 using recursion. 



public class PrintNumber
{
	
	public static void main(String [] x)
	{
		int n=10;
		
		printNumber(n);
		
	}
	static  void printNumber(int n)
	{
		if(n==0)
		{
			return;
		}
		System.out.print(n+ " ");
		printNumber(n-1);
	}
}


