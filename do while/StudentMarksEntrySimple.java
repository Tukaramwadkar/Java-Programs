/* Student Marks Entry**

**Description:**

* Keep asking for student marks in a do-while loop.
* If marks are negative, **continue** to skip and ask again.
* If "stop" is entered, **break**.
* Finally, display average marks of valid entries.
*/

import java.util.Scanner;

public class StudentMarksEntrySimple {
    public static void main(String[] x) {
        Scanner sc = new Scanner(System.in);
        String input;
        double total = 0;
        int count = 0;

        do {
            System.out.print("Enter marks (or 'stop' to finish): ");
            input = sc.next();

            if (input.equalsIgnoreCase("stop")) {
                break;
            }

            double marks = Double.parseDouble(input);

            if (marks < 0) {
				System.out.println("Entered marks is negative, please correct Entered!");
                continue;
            }

            total += marks;
            count++;

        } while (true);

        if (count > 0) {
            System.out.println("Average Marks = " + (total / count));
        } else {
            System.out.println("No valid marks entered.");
        }

       
    }
}