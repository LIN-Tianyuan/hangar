package dev.hangar.m1.e09;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Exercise 9: exact decimal maths for measurements. Never use double here. */
public final class Limits {

    private static final BigDecimal LBF_FT_PER_NM = new BigDecimal("0.737562149");
    private static final BigDecimal PSI_PER_BAR = new BigDecimal("14.5037738");

    private Limits() {
    }

    /** N.m -> lbf.ft, 2 decimals, HALF_UP. 27 -> 19.91 */
    public static BigDecimal nmToLbfFt(BigDecimal nm) {
        // TODO exercise 9
        throw new UnsupportedOperationException("TODO");
    }

    /** bar -> psi, 2 decimals, HALF_UP. 14.1 -> 204.50 */
    public static BigDecimal barToPsi(BigDecimal bar) {
        // TODO exercise 9
        throw new UnsupportedOperationException("TODO");
    }

    /** min <= value <= max. "25.0" counts as equal to "25". */
    public static boolean withinLimits(BigDecimal value, BigDecimal min, BigDecimal max) {
        // TODO exercise 9
        throw new UnsupportedOperationException("TODO");
    }

    /** Average of the values, 2 decimals, HALF_UP. Throws IllegalArgumentException if there are none. */
    public static BigDecimal average(java.util.List<BigDecimal> values) {
        // TODO exercise 9
        throw new UnsupportedOperationException("TODO");
    }
}
