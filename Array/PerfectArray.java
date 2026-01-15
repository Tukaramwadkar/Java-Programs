//Q20. Write a java program to find perfect number of a array.

public class PerfectArray 
{
    public static void main(String[] args) 
	{
        int arr[] = {6, 28, 12, 15, 496, 20};
        int n = arr.length;

        System.out.print("Perfect numbers in array: ");
        for (int i = 0; i < n; i++) 
		{
            int num = arr[i];
            int sum = 0;

            
            for (int j = 1; j <= num / 2; j++) 
			{
                if (num % j == 0) 
				{
                    sum += j;
                }
            }

            
            if (sum == num) 
			{
                System.out.print(num + " ");
            }
        }
    }
}
