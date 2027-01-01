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
        return nm.multiply(LBF_FT_PER_NM).setScale(2, RoundingMode.HALF_UP);
    }

    /** bar -> psi, 2 decimals, HALF_UP. 14.1 -> 204.50 */
    public static BigDecimal barToPsi(BigDecimal bar) {
        return bar.multiply(PSI_PER_BAR).setScale(2, RoundingMode.HALF_UP);
    }

    /** min <= value <= max. "25.0" counts as equal to "25". */
    public static boolean withinLimits(BigDecimal value, BigDecimal min, BigDecimal max) {
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }

    /** Average of the values, 2 decimals, HALF_UP. Throws IllegalArgumentException if there are none. */
    public static BigDecimal average(java.util.List<BigDecimal> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("no values");
        }
        BigDecimal sum = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(values.size()), 2, RoundingMode.HALF_UP);
    }
}