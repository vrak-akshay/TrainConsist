import java.util.HashSet;
import java.util.Scanner;

public class trainConsist {
    public static void main(String[] args) {
        HashSet<String> bogieIds = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Bogie ID 2.Display Unique IDs 3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter bogie ID:");
                    String id = sc.nextLine();
                    if (bogieIds.add(id)) {
                        System.out.println("Added");
                    } else {
                        System.out.println("Duplicate Ignored");
                    }
                    break;

                case 2:
                    System.out.println("Unique Bogie IDs:");
                    for (String b : bogieIds) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    return;
            }
        }
    }
}