// Q.3 Check Palindrome Using Two Pointers Check if a string is a palindrome 
//using the two-pointer approach.

import java.util.*;

public class PalindromeArray 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }

        int left = 0, right = n - 1;
        boolean isPalindrome = true;

        
        while (left < right) 
		{
            if (arr[left] != arr[right]) 
			{
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Array is a Palindrome");
        } else {
            System.out.println("Array is NOT a Palindrome");
        }
    }
}
