package dev.hangar.m1.e06;

import dev.hangar.m1.e01.Registrations;
import dev.hangar.m1.e02.Aircraft;
import java.util.List;
import java.util.Optional;

/** Exercise 6: finding an aircraft. Never return null: use Optional. */
public final class FleetLookup {

    private FleetLookup() {
    }

    /** The aircraft with this registration. The search ignores case and surrounding spaces. */
    public static Optional<Aircraft> findByRegistration(List<Aircraft> fleet, String raw) {
        // TODO exercise 6
        throw new UnsupportedOperationException("TODO");
    }

    /** The type of the aircraft with this registration, or "UNKNOWN". */
    public static String typeOf(List<Aircraft> fleet, String raw) {
        // TODO exercise 6
        throw new UnsupportedOperationException("TODO");
    }
}
