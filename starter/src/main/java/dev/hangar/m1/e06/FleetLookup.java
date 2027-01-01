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
        String wanted = Registrations.normalize(raw);
        return fleet.stream()
                .filter(a -> a.registration().equals(wanted))
                .findFirst();
    }

    /** The type of the aircraft with this registration, or "UNKNOWN". */
    public static String typeOf(List<Aircraft> fleet, String raw) {
        return findByRegistration(fleet, raw)
                .map(Aircraft::type)
                .orElse("UNKNOWN");
    }
}