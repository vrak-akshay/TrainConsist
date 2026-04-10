import java.util.*;

public class trainConsist {

    public static void main(String[] args) {

        String[] bogieTypes = {"Sleeper", "AC Chair", "First Class", "General"};

        Arrays.sort(bogieTypes);

        System.out.println("Sorted Bogie Types:");
        for (String type : bogieTypes) {
            System.out.println(type);
        }

        System.out.println("Program continues...");
    }
}