package dev.hangar.m1.e02;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AircraftTest {

    @Test
    void recordsGiveEqualsAndToStringForFree() {
        var a = new Aircraft("F-HBXA", "A320");
        var b = new Aircraft("F-HBXA", "A320");
        assertThat(a).isEqualTo(b);
        assertThat(a.hashCode()).isEqualTo(b.hashCode());
        assertThat(a.toString()).isEqualTo("Aircraft[registration=F-HBXA, type=A320]");
    }

    @Test
    void normalisesRegistrationAndType() {
        var a = new Aircraft(" f-hbxa ", " A320 ");
        assertThat(a.registration()).isEqualTo("F-HBXA");
        assertThat(a.type()).isEqualTo("A320");
        assertThat(a).isEqualTo(new Aircraft("F-HBXA", "A320"));
    }

    @Test
    void refusesInvalidRegistration() {
        assertThatThrownBy(() -> new Aircraft("F_HBXA", "A320"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("F_HBXA");
        assertThatThrownBy(() -> new Aircraft(null, "A320"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void refusesMissingType() {
        assertThatThrownBy(() -> new Aircraft("F-HBXA", "  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Aircraft("F-HBXA", null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
