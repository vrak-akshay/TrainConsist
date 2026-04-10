import java.util.*;

class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

@FunctionalInterface
interface SafetyRule {
    boolean validate(GoodsBogie b);
}

public class trainConsist {

    public static void main(String[] args) {

        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Rectangular", "Coal"));
        bogies.add(new GoodsBogie("Cylindrical", "Oil"));
        bogies.add(new GoodsBogie("Rectangular", "Grain"));

        SafetyRule rule = b -> {
            if (b.type.equals("Cylindrical")) {
                return b.cargo.equalsIgnoreCase("Oil") || b.cargo.equalsIgnoreCase("Gas");
            }
            return true;
        };

        boolean isSafe = bogies.stream()
                .allMatch(b -> rule.validate(b));

        if (isSafe) {
            System.out.println("Train is SAFE");
        } else {
            System.out.println("Train is NOT SAFE");
        }

        System.out.println("Program continues...");
    }
}