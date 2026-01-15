import java.util.Scanner;

public class AsciiToChar 
{
    public static void main(String[] x)
	{
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an ASCII value:");
        int ascii = scanner.nextInt();

        char character = (char) ascii; 
        System.out.println("Character for ASCII value " + ascii + " is: " + character);
    }
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program>javac AsciiToChar.java

C:\Users\Tukaram Wadkar\Desktop\Java program>java AsciiToChar
Enter an ASCII value:
83
Character for ASCII value 83 is: S