import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class trainConsist {
    public static void main(String[] args) {
        HashSet<String> uniqueIds = new HashSet<>();
        LinkedList<String> consist = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Bogie ID 2.Display Unique IDs 3.Manage Consist 4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter bogie ID:");
                    String id = sc.nextLine();
                    if (uniqueIds.add(id)) {
                        System.out.println("Added");
                    } else {
                        System.out.println("Duplicate Ignored");
                    }
                    break;

                case 2:
                    System.out.println("Unique Bogie IDs:");
                    for (String b : uniqueIds) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    consist.clear();
                    consist.add("Engine");
                    consist.add("Sleeper");
                    consist.add("AC");
                    consist.add("Cargo");
                    consist.add("Guard");

                    consist.add(2, "Pantry");

                    consist.removeFirst();
                    consist.removeLast();

                    System.out.println("Final Train Consist:");
                    for (String b : consist) {
                        System.out.println(b);
                    }
                    break;

                case 4:
                    return;
            }
        }
    }
}