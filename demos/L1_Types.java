public class L1_Types {

    // A method: parameter types and return type are written explicitly.
    static double torqueInLbfFt(double nm) {
        return nm * 0.737562149;
    }

    // Overloading: same name, different parameter types.
    static String describe(int steps) {
        return steps + " steps";
    }

    static String describe(String registration) {
        return "aircraft " + registration;
    }

    public static void main(String[] args) {
        int steps = 3;
        long flightHours = 12_500L;
        double pressure = 14.1;
        boolean dualInspection = true;
        String registration = "F-HBXA";
        var type = "A320";            // var: the compiler infers String

        System.out.println(steps + " " + flightHours + " " + pressure + " " + dualInspection);
        System.out.println(registration + " / " + type);

        // Integer division, just like Python's //
        System.out.println(7 / 2);
        System.out.println(7 / 2.0);

        System.out.println(torqueInLbfFt(27));
        System.out.println(describe(4));
        System.out.println(describe("F-HBXA"));

        // == compares identity, equals() compares content
        String a = "F-HBXA";
        String b = "f-hbxa".toUpperCase();
        System.out.println(a == b);
        System.out.println(a.equals(b));

        // Some String methods
        System.out.println("  f-hbxa ".strip().toUpperCase());
        System.out.println("F-HBXA".replace("-", ""));
        System.out.println("F-HBXA".matches("[A-Z0-9-]{3,10}"));
        System.out.println("F-HBXA".length());
    }
}