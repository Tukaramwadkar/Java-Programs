import java.util.*;
public class CategoryAge
{
	public static void main(String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age here");
		int Age=sc.nextInt();
		
		String result=(Age>=13 && Age<=19)? "Teen"
		              :(Age>=20 && Age<=59)? "Adult"
					  :(Age >=60)?"Senior"
					  :":Not categorized";
					  
		System.out.println(result);

	}
}

//output

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java CategoryAge
Enter Age here
12
:Not categorized

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java CategoryAge
Enter Age here
15
Teen

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java CategoryAge
Enter Age here
24
Adult

C:\Users\Tukaram Wadkar\Desktop\Java program\java scanner class>java CategoryAge
Enter Age here
65
Senior