package dev.hangar.m1.e07;

/** Exercise 7: describe a reading. Use a switch with patterns, no if/instanceof chain. */
public final class Readings {

    private Readings() {
    }

    /**
     * Torque(27)        -> "27 N.m"
     * Pressure(14.1)    -> "14.1 bar"
     * Visual(true, _)   -> "visual OK"
     * Visual(false, r)  -> "visual NOT OK: " + r
     */
    public static String describe(Reading reading) {
        return switch (reading) {
            case Reading.Torque t -> t.value().toPlainString() + " N.m";
            case Reading.Pressure p -> p.value().toPlainString() + " bar";
            case Reading.Visual v when v.ok() -> "visual OK";
            case Reading.Visual v -> "visual NOT OK: " + v.remark();
        };
    }

    /** Does this reading need an inspector to look at it? Only a failed visual check does. */
    public static boolean needsAttention(Reading reading) {
        return switch (reading) {
            case Reading.Visual(boolean ok, String remark) -> !ok;
            case Reading.Torque t -> false;
            case Reading.Pressure p -> false;
        };
    }
}