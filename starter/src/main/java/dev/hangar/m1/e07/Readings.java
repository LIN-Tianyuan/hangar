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
        // TODO exercise 7
        throw new UnsupportedOperationException("TODO");
    }

    /** Does this reading need an inspector to look at it? Only a failed visual check does. */
    public static boolean needsAttention(Reading reading) {
        // TODO exercise 7
        throw new UnsupportedOperationException("TODO");
    }
}
