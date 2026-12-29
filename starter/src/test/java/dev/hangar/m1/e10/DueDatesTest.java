package dev.hangar.m1.e10;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;

class DueDatesTest {

    private final Instant performed = Instant.parse("2026-07-14T08:30:00Z");

    @Test
    void computesNextDueDate() {
        assertThat(DueDates.nextDue(performed, 30)).isEqualTo(Instant.parse("2026-08-13T08:30:00Z"));
    }

    @Test
    void overdueUsesTheGivenClock() {
        Instant due = DueDates.nextDue(performed, 15);
        Clock before = Clock.fixed(Instant.parse("2026-07-20T00:00:00Z"), ZoneOffset.UTC);
        Clock exactlyThen = Clock.fixed(due, ZoneOffset.UTC);
        Clock after = Clock.fixed(Instant.parse("2026-08-01T00:00:00Z"), ZoneOffset.UTC);

        assertThat(DueDates.isOverdue(due, before)).isFalse();
        assertThat(DueDates.isOverdue(due, exactlyThen)).isFalse();
        assertThat(DueDates.isOverdue(due, after)).isTrue();
    }

    @Test
    void formatsInParisTimeSummerAndWinter() {
        assertThat(DueDates.formatParis(Instant.parse("2026-07-14T08:30:00Z"))).isEqualTo("14/07/2026 10:30");
        assertThat(DueDates.formatParis(Instant.parse("2026-12-27T08:30:00Z"))).isEqualTo("27/12/2026 09:30");
        assertThat(DueDates.formatParis(Instant.parse("2026-12-31T23:30:00Z"))).isEqualTo("01/01/2027 00:30");
    }
}
