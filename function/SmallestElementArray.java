// 8. Find Smallest Element in an Array 
// ○ Write a function findMin(int arr[]) that returns the smallest element in 
// the array. 
// ○ Call it from main().

public class SmallestElementArray
{
	public static void main(String [] x)
	{
		int a[]={1,3,5,7,};
		int min=findMin(a);
		System.out.println("Smallest element in array are:"+min);
	}
	public static int findMin(int a[])
	{
		int min=a[0];
		for(int i=1; i<a.length; i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		return min;
	}
}
	