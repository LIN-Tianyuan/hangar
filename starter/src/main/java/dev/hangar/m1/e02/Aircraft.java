package dev.hangar.m1.e02;

import dev.hangar.m1.e01.Registrations;

/**
 * Exercise 2: an aircraft.
 * The compact constructor must:
 *  - refuse an invalid registration (IllegalArgumentException, message contains the bad value)
 *  - refuse a null or blank type (IllegalArgumentException)
 *  - store the registration normalised ("f-hbxa" -> "F-HBXA") and the type stripped.
 */
public record Aircraft(String registration, String type) {

    public Aircraft {
        if (!Registrations.isValid(registration)) {
            throw new IllegalArgumentException("invalid registration: " + registration);
        }
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("type is required");
        }
        registration = Registrations.normalize(registration);
        type = type.strip();
    }
}
