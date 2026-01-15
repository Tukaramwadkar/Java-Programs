// Q7 Reverse an Array In-Place Reverse an array using the two-pointer technique.



import java.util.*;
public class ReverseArray
{
	public static void main(String [] x)
	{
		int a[]={1,2,3,4,5};
		
		for(int left=0, right=a.length-1; left<right; left++, right--)
		{
			int temp=a[left];
			a[left]=a[right];
			a[right]=temp;
		}
		
		System.out.println("Reversed array:"  +Arrays.toString(a));
		
	}
}