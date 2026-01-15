/*
Q11. Find Second Largest Element
Class: ArraySecondLargest
Functions:
void inputArray(int arr[])
int findSecondLargest()
Logic: First find max, then find element just smaller than max.
*/

import java.util.*;
class ArraySecondLargest
{
	int a[];
	void inputArray(int arr[])
	{
		a=arr;
	}
	int findSecondLargest()
	{
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]>max)
			{
				smax=max;
				max=a[i];
			}
			else if(a[i]>smax && a[i] != max)
			{
				smax=a[i];
			}
		}
		return smax;
	}
}
public class ArrayClassQ11
{
	public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        ArraySecondLargest obj = new ArraySecondLargest();
        obj.inputArray(a);

        int result = obj.findSecondLargest();
        
		System.out.println("Second Largest Element: " + result);
    
    }
}