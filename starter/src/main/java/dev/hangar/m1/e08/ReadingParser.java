package dev.hangar.m1.e08;

import dev.hangar.m1.e07.Reading;
import java.math.BigDecimal;

/**
 * Exercise 8: turn what a technician typed into a Reading.
 *
 *   "27 N.m"        -> Torque(27)
 *   "14,1 bar"      -> Pressure(14.1)     (a decimal comma is accepted)
 *   "OK"            -> Visual(true, "")
 *   "NOK: cracked"  -> Visual(false, "cracked")
 *
 * Units and OK/NOK are case-insensitive, surrounding spaces are ignored.
 * Anything else throws InvalidReadingException. When the number is the problem,
 * keep the NumberFormatException as the cause.
 */
public final class ReadingParser {

    private ReadingParser() {
    }

    public static Reading parse(String input) {
        if (input == null || input.isBlank()) {
            throw new InvalidReadingException(String.valueOf(input), "empty input");
        }
        String text = input.strip();

        if (text.equalsIgnoreCase("OK")) {
            return new Reading.Visual(true, "");
        }
        if (text.toUpperCase().startsWith("NOK:")) {
            return new Reading.Visual(false, text.substring(4).strip());
        }

        String[] parts = text.split("\\s+");
        if (parts.length != 2) {
            throw new InvalidReadingException(input, "expected '<number> <unit>'");
        }
        BigDecimal value = number(input, parts[0]);
        return switch (parts[1].toLowerCase()) {
            case "n.m" -> new Reading.Torque(value);
            case "bar" -> new Reading.Pressure(value);
            default -> throw new InvalidReadingException(input, "unknown unit '" + parts[1] + "'");
        };
    }

    private static BigDecimal number(String input, String text) {
        try {
            return new BigDecimal(text.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidReadingException(input, "not a number", e);
        }
    }
}