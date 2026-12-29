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
        // TODO exercise 8
        throw new UnsupportedOperationException("TODO");
    }

}
