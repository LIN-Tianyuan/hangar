package dev.hangar.m1.e01;

/** Exercise 1: aircraft registrations such as "F-HBXA". */
public final class Registrations {

    private Registrations() {
    }

    /** Removes surrounding spaces and converts to upper case: " f-hbxa " -> "F-HBXA". */
    public static String normalize(String raw) {
        return raw.strip().toUpperCase();
    }

    /**
     * A valid registration, once normalised, has 3 to 10 characters,
     * uses only A-Z, 0-9 and '-', and does not start or end with '-'.
     * null is not valid.
     */
    public static boolean isValid(String raw) {
        if (raw == null) {
            return false;
        }
        return normalize(raw).matches("[A-Z0-9][A-Z0-9-]{1,8}[A-Z0-9]");
    }

    /** The legacy MRO system wants registrations without dashes: "f-hbxa" -> "FHBXA". */
    public static String withoutDash(String raw) {
        return normalize(raw).replace("-", "");
    }
}