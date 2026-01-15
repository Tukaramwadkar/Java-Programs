// Q19. Write a java program to find prime number of a array.

public class PrimeArray 
{
    public static void main(String[] args) 
	{
        int arr[] = {2, 3, 4, 5, 10, 11, 15, 17};
        int n = arr.length;

        System.out.print("Prime numbers in array: ");
        for (int i = 0; i < n; i++) 
		{
            int num = arr[i];
            boolean isPrime = true;

            if (num <= 1) 
			{
                isPrime = false;   
            } else {
                for (int j = 2; j <= num / 2; j++) {
                    if (num % j == 0) {
                        isPrime = false;  
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }
}
