import java.util.*;

class UnsafeCargoException extends RuntimeException {
    UnsafeCargoException(String message) {
        super(message);
    }
}

class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type) {
        this.type = type;
    }

    void assignCargo(String cargo) {
        if (type.equalsIgnoreCase("Cylindrical")) {
            if (!(cargo.equalsIgnoreCase("Oil") || cargo.equalsIgnoreCase("Gas"))) {
                throw new UnsafeCargoException("Unsafe cargo for Cylindrical Bogie");
            }
        }
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return type + " (" + cargo + ")";
    }
}

public class trainConsist {

    public static void main(String[] args) {

        GoodsBogie bogie = new GoodsBogie("Cylindrical");

        try {
            bogie.assignCargo("Coal");
            System.out.println("Cargo assigned successfully");
        } catch (UnsafeCargoException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Logging complete. Cleanup done.");
        }

        System.out.println("Program continues safely...");
    }
}