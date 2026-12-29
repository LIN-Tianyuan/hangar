package dev.hangar.m1.e10;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/** Exercise 10: when is the next inspection due? Always store Instant (UTC); convert only for display. */
public final class DueDates {

    private static final ZoneId PARIS = ZoneId.of("Europe/Paris");
    private static final DateTimeFormatter FR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private DueDates() {
    }

    /** The task is due this many days after it was performed. */
    public static Instant nextDue(Instant performedAt, int intervalDays) {
        // TODO exercise 10
        throw new UnsupportedOperationException("TODO");
    }

    /** Overdue means "now" is strictly after the due date. Read "now" from the clock, never Instant.now(). */
    public static boolean isOverdue(Instant due, Clock clock) {
        // TODO exercise 10
        throw new UnsupportedOperationException("TODO");
    }

    /** Paris local time, "dd/MM/yyyy HH:mm". Summer time must be handled. */
    public static String formatParis(Instant instant) {
        // TODO exercise 10
        throw new UnsupportedOperationException("TODO");
    }
}
