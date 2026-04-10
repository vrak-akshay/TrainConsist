import java.util.*;

public class trainConsist {

    public static void main(String[] args) {

        String[] bogieIds = {"BG101", "BG205", "BG150", "BG320", "BG275"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        boolean found = false;

        for (String id : bogieIds) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Bogie ID found");
        } else {
            System.out.println("Bogie ID not found");
        }

        System.out.println("Program continues...");
    }
}