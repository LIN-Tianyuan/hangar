package dev.hangar.m1.e07;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ReadingsTest {

    @Test
    void describesEachKindOfReading() {
        assertThat(Readings.describe(new Reading.Torque(new BigDecimal("27")))).isEqualTo("27 N.m");
        assertThat(Readings.describe(new Reading.Pressure(new BigDecimal("14.1")))).isEqualTo("14.1 bar");
        assertThat(Readings.describe(new Reading.Visual(true, ""))).isEqualTo("visual OK");
        assertThat(Readings.describe(new Reading.Visual(false, "crack on rim")))
                .isEqualTo("visual NOT OK: crack on rim");
    }

    @Test
    void onlyFailedVisualChecksNeedAttention() {
        assertThat(Readings.needsAttention(new Reading.Visual(false, "crack"))).isTrue();
        assertThat(Readings.needsAttention(new Reading.Visual(true, ""))).isFalse();
        assertThat(Readings.needsAttention(new Reading.Torque(new BigDecimal("27")))).isFalse();
        assertThat(Readings.needsAttention(new Reading.Pressure(new BigDecimal("14.1")))).isFalse();
    }
}
