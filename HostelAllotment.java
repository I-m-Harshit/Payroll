
import java.util.Scanner;

class Student {

    String name;
    String gender;
    String course;
    boolean allotted = false;
}

public class HostelAllotment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int n = 21;

        Student[] s = new Student[n];

        
        for (int i = 0; i < n; i++) {

            s[i] = new Student();

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            s[i].name = sc.nextLine();

            System.out.print("Enter gender (Boy/Girl): ");
            s[i].gender = sc.nextLine();

            System.out.print("Enter course (UG/PG): ");
            s[i].course = sc.nextLine();
        }

        int room = 1;

        
        for (int i = 0; i < n - 1; i++) {

            if (s[i].allotted == true) {
                continue;
            }

            int partner = -1;

            
            for (int j = i + 1; j < n; j++) {

                if (s[j].allotted == false &&
                    s[i].gender.equalsIgnoreCase(s[j].gender) &&
                    s[i].course.equalsIgnoreCase(s[j].course)) {

                    partner = j;
                    break;
                }
            }

            
            if (partner == -1) {

                for (int j = i + 1; j < n; j++) {

                    if (s[j].allotted == false &&
                        s[i].gender.equalsIgnoreCase(s[j].gender)) {

                        partner = j;
                        break;
                    }
                }
            }

            
            if (partner != -1) {

                s[i].allotted = true;
                s[partner].allotted = true;

                System.out.println("\nRoom " + room + ":");

                System.out.println(s[i].name + " - " +
                    s[i].gender + " - " + s[i].course);

                System.out.println(s[partner].name + " - " +
                    s[partner].gender + " - " + s[partner].course);

                room++;
            }
        }

        
        System.out.println("\n===== STUDENTS WITHOUT ROOM =====");

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (s[i].allotted == false) {

                System.out.println(s[i].name + " - Not Allotted");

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
