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
        return fleet.stream()
                .collect(Collectors.groupingBy(Aircraft::type, Collectors.counting()));
    }

    /** Registrations of the given type, sorted alphabetically. */
    public static List<String> registrationsOfType(List<Aircraft> fleet, String type) {
        return fleet.stream()
                .filter(a -> a.type().equals(type))
                .map(Aircraft::registration)
                .sorted()
                .toList();
    }
}