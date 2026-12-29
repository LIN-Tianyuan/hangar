package dev.hangar.m1.e01;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RegistrationsTest {

    @Test
    void normalizeTrimsAndUppercases() {
        assertThat(Registrations.normalize(" f-hbxa ")).isEqualTo("F-HBXA");
        assertThat(Registrations.normalize("N12345")).isEqualTo("N12345");
    }

    @Test
    void acceptsValidRegistrations() {
        assertThat(Registrations.isValid("F-HBXA")).isTrue();
        assertThat(Registrations.isValid(" f-hbxa ")).isTrue();
        assertThat(Registrations.isValid("N12345")).isTrue();
        assertThat(Registrations.isValid("D-AIZZ")).isTrue();
    }

    @Test
    void rejectsInvalidRegistrations() {
        assertThat(Registrations.isValid(null)).isFalse();
        assertThat(Registrations.isValid("")).isFalse();
        assertThat(Registrations.isValid("AB")).isFalse();
        assertThat(Registrations.isValid("F_HBXA")).isFalse();
        assertThat(Registrations.isValid("-FHBXA")).isFalse();
        assertThat(Registrations.isValid("FHBXA-")).isFalse();
        assertThat(Registrations.isValid("F-HBXAAAAAA")).isFalse();
    }

    @Test
    void removesDashesForLegacySystem() {
        assertThat(Registrations.withoutDash("f-hbxa")).isEqualTo("FHBXA");
        assertThat(Registrations.withoutDash("N12345")).isEqualTo("N12345");
    }
}
