package dev.hangar.m1.e05;

import dev.hangar.m1.e02.Aircraft;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Exercise 5: statistics about a fleet. */
public final class FleetStats {

    private FleetStats() {
    }

    /** How many aircraft of each type: {A320=2, B737=1}. */
    public static Map<String, Long> countByType(List<Aircraft> fleet) {
        // TODO exercise 5
        throw new UnsupportedOperationException("TODO");
    }

    /** Registrations of the given type, sorted alphabetically. */
    public static List<String> registrationsOfType(List<Aircraft> fleet, String type) {
        // TODO exercise 5
        throw new UnsupportedOperationException("TODO");
    }
}
