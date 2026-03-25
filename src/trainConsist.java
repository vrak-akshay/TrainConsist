import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class trainConsist {
    public static void main(String[] args) {
        List<Bogie> bogies = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Bogie 2.Sort and Display 3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter bogie name:");
                    String name = sc.nextLine();
                    System.out.println("Enter capacity:");
                    int cap = sc.nextInt();
                    sc.nextLine();
                    bogies.add(new Bogie(name, cap));
                    break;

                case 2:
                    bogies.sort(Comparator.comparingInt(b -> b.capacity));
                    System.out.println("Sorted Bogies:");
                    for (Bogie b : bogies) {
                        System.out.println(b.name + " : " + b.capacity);
                    }
                    break;

                case 3:
                    return;
            }
        }
    }
}