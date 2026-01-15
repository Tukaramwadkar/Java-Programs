
//Q.1 Sum of Two Numbers Equals Target Given a sorted array and a target, check 
  //if there are two numbers that sum up to the target.


import java.util.*;

public class TwoSumSorted
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        int left = 0, right = n - 1;
        boolean found = false;

        
        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("Pair found: " + arr[left] + " + " + arr[right] + " = " + target);
                found = true;
                break;   
            } else if (sum < target) {
                left++;   
            } else {
                right--;  
            }
        }

        if (!found) {
            System.out.println("No pair found with sum = " + target);
        }
    }
}
