package dev.hangar.m1.e06;

import static org.assertj.core.api.Assertions.assertThat;

import dev.hangar.m1.e02.Aircraft;
import java.util.List;
import org.junit.jupiter.api.Test;

class FleetLookupTest {

    private final Aircraft hbxa = new Aircraft("F-HBXA", "A320");
    private final List<Aircraft> fleet = List.of(hbxa, new Aircraft("D-AIZZ", "B737"));

    @Test
    void findsIgnoringCaseAndSpaces() {
        assertThat(FleetLookup.findByRegistration(fleet, " f-hbxa ")).contains(hbxa);
    }

    @Test
    void returnsEmptyInsteadOfNull() {
        assertThat(FleetLookup.findByRegistration(fleet, "N12345")).isEmpty();
    }

    @Test
    void typeOfFallsBackToUnknown() {
        assertThat(FleetLookup.typeOf(fleet, "d-aizz")).isEqualTo("B737");
        assertThat(FleetLookup.typeOf(fleet, "N12345")).isEqualTo("UNKNOWN");
    }
}
