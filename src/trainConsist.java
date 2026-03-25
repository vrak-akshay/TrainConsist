import java.util.ArrayList;
import java.util.Scanner;

public class trainConsist {
    public static void main(String[] args) {
        ArrayList<String> bogies = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Bogie 2.Display 3.Remove 4.Check 5.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter bogie name:");
                    String name = sc.nextLine();
                    bogies.add(name);
                    break;

                case 2:
                    System.out.println("Bogies:");
                    for (String b : bogies) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    System.out.println("Enter bogie to remove:");
                    String rem = sc.nextLine();
                    bogies.remove(rem);
                    break;

                case 4:
                    System.out.println("Enter bogie to check:");
                    String chk = sc.nextLine();
                    if (bogies.contains(chk)) {
                        System.out.println("Exists");
                    } else {
                        System.out.println("Not Exists");
                    }
                    break;

                case 5:
                    return;
            }
        }
    }
}