package dev.hangar.m1.e07;

import java.math.BigDecimal;

/** What a technician records for a step. Given: nothing to change here. */
public sealed interface Reading permits Reading.Torque, Reading.Pressure, Reading.Visual {

    /** A torque in N.m. */
    record Torque(BigDecimal value) implements Reading {
    }

    /** A pressure in bar. */
    record Pressure(BigDecimal value) implements Reading {
    }

    /** A visual check: OK or not, with a remark. */
    record Visual(boolean ok, String remark) implements Reading {
    }
}
