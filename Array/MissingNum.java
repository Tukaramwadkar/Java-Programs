//6.Write a program to find the missing number in an array of n consecutive integers. 

public class MissingNum
{
	public static void main(String [] x)
	{
		int a[]={1,2,4,5};
		int n=5;
		
		int expectedsum=n*(n+1)/2;
		
		int actualsum=0;
		
		for(int i=0; i<a.length; i++)
		{
			actualsum=actualsum+a[i];
		}
		
		int missing=expectedsum-actualsum;
		
		System.out.println("Missing value is :" +missing);
	}
}