package dev.hangar.m1.e05;

import static org.assertj.core.api.Assertions.assertThat;

import dev.hangar.m1.e02.Aircraft;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class FleetStatsTest {

    private final List<Aircraft> fleet = List.of(
            new Aircraft("F-HBXA", "A320"),
            new Aircraft("D-AIZZ", "B737"),
            new Aircraft("F-GKXN", "A320"));

    @Test
    void countsAircraftByType() {
        assertThat(FleetStats.countByType(fleet)).isEqualTo(Map.of("A320", 2L, "B737", 1L));
        assertThat(FleetStats.countByType(List.of())).isEmpty();
    }

    @Test
    void listsRegistrationsOfOneTypeSorted() {
        assertThat(FleetStats.registrationsOfType(fleet, "A320")).containsExactly("F-GKXN", "F-HBXA");
        assertThat(FleetStats.registrationsOfType(fleet, "ATR72")).isEmpty();
    }
}
