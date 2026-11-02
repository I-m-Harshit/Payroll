
import java.util.Scanner;

public class BasicHostelAllotment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        int n = 21;

        
        String[] name = new String[n];
        String[] gender = new String[n];
        String[] course = new String[n];

        
        boolean[] allotted = new boolean[n];

        
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            name[i] = sc.nextLine();

            System.out.print("Enter gender (Boy/Girl): ");
            gender[i] = sc.nextLine();

            System.out.print("Enter course (UG/PG): ");
            course[i] = sc.nextLine();

        }

        int room = 1;

        
        for (int i = 0; i < n; i++) {

            
            if (allotted[i] == true) {
                continue;
            }

            int partner = -1;

          
            for (int j = i + 1; j < n; j++) {

                if (allotted[j] == false &&
                    gender[i].equalsIgnoreCase(gender[j]) &&
                    course[i].equalsIgnoreCase(course[j])) {

                    partner = j;
                    break;
                }
            }

            
            if (partner == -1) {

                for (int j = i + 1; j < n; j++) {

                    if (allotted[j] == false &&
                        gender[i].equalsIgnoreCase(gender[j])) {

                        partner = j;
                        break;
                    }
                }
            }

            
            if (partner != -1) {

                allotted[i] = true;
                allotted[partner] = true;

                System.out.println("\nRoom " + room + ":");

                System.out.println(name[i] + " - " +
                    gender[i] + " - " + course[i]);

                System.out.println(name[partner] + " - " +
                    gender[partner] + " - " + course[partner]);

                room++;
            }
        }

        
        System.out.println("\n===== STUDENTS WITHOUT ROOM =====");

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (allotted[i] == false) {

                System.out.println(name[i] + " - Not Allotted");

                found = true;
            }
        }

        if (found == false) {
            System.out.println("All students have been allotted rooms.");
        }

       
        System.out.println("\nTotal rooms allotted: " + (room - 1));

        sc.close();
    }
}
