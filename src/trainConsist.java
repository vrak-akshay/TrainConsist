import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class trainConsist {
    public static void main(String[] args) {
        HashMap<String, Integer> bogieCapacity = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Bogie Capacity 2.Display Capacities 3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter bogie name:");
                    String name = sc.nextLine();
                    System.out.println("Enter capacity:");
                    int cap = sc.nextInt();
                    sc.nextLine();
                    bogieCapacity.put(name, cap);
                    break;

                case 2:
                    System.out.println("Bogie Capacities:");
                    for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 3:
                    return;
            }
        }
    }
}