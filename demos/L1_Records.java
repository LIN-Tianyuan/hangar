public class L1_Records {

    // The "old" way: a plain class. Everything written by hand.
    static class AircraftClass {
        private final String registration;
        private final String type;

        AircraftClass(String registration, String type) {
            this.registration = registration;
            this.type = type;
        }

        String registration() { return registration; }
        String type() { return type; }
    }

    // The modern way: a record. Constructor, accessors, equals, hashCode, toString for free.
    record Aircraft(String registration, String type) {
        // Compact constructor: validate and normalise before the fields are set.
        Aircraft {
            if (registration == null || registration.isBlank()) {
                throw new IllegalArgumentException("registration is required");
            }
            registration = registration.strip().toUpperCase();
        }
    }

    enum WorkOrderStatus { OPEN, IN_PROGRESS, CLOSED }

    static String label(WorkOrderStatus status) {
        // switch expression: returns a value, no fall-through, no break.
        return switch (status) {
            case OPEN -> "Ouvert";
            case IN_PROGRESS -> "En cours";
            case CLOSED -> "Clôturé";
        };
    }

    public static void main(String[] args) {
        var c1 = new AircraftClass("F-HBXA", "A320");
        var c2 = new AircraftClass("F-HBXA", "A320");
        System.out.println(c1.equals(c2));
        System.out.println(c1);

        var r1 = new Aircraft(" f-hbxa ", "A320");
        var r2 = new Aircraft("F-HBXA", "A320");
        System.out.println(r1.equals(r2));
        System.out.println(r1);
        System.out.println(r1.registration());

        try {
            new Aircraft("  ", "A320");
        } catch (IllegalArgumentException e) {
            System.out.println("refused: " + e.getMessage());
        }

        for (WorkOrderStatus s : WorkOrderStatus.values()) {
            System.out.println(s + " -> " + label(s));
        }
        System.out.println(WorkOrderStatus.valueOf("CLOSED").ordinal());
    }
}