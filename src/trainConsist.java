import java.util.*;
import java.util.stream.Collectors;

class PassengerBogie {
    String type;
    int capacity;

    PassengerBogie(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return type + " (Capacity: " + capacity + ")";
    }
}

public class trainConsist {

    public static void main(String[] args) {

        // Step 1: Create list of passenger bogies
        List<PassengerBogie> bogies = new ArrayList<>();

        bogies.add(new PassengerBogie("Sleeper", 72));
        bogies.add(new PassengerBogie("AC Chair", 50));
        bogies.add(new PassengerBogie("First Class", 30));
        bogies.add(new PassengerBogie("General", 90));

        System.out.println("All Passenger Bogies:");
        bogies.forEach(System.out::println);

        // Step 2: Convert to stream + apply filter
        List<PassengerBogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 50)   // condition
                .collect(Collectors.toList());

        // Step 3: Display filtered result
        System.out.println("\nFiltered Bogies (Capacity > 50):");
        filteredBogies.forEach(System.out::println);

        System.out.println("\nSystem continues...");
    }
}