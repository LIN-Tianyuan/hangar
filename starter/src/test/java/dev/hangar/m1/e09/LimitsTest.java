package dev.hangar.m1.e09;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class LimitsTest {

    private static BigDecimal d(String s) {
        return new BigDecimal(s);
    }

    @Test
    void convertsTorque() {
        assertThat(Limits.nmToLbfFt(d("27"))).isEqualTo(d("19.91"));
        assertThat(Limits.nmToLbfFt(d("0"))).isEqualTo(d("0.00"));
    }

    @Test
    void convertsPressureKeepingTwoDecimals() {
        // isEqualTo on BigDecimal also checks the scale: 204.5 would fail, 204.50 is required
        assertThat(Limits.barToPsi(d("14.1"))).isEqualTo(d("204.50"));
    }

    @Test
    void limitsAreInclusiveAndIgnoreScale() {
        assertThat(Limits.withinLimits(d("27"), d("25"), d("30"))).isTrue();
        assertThat(Limits.withinLimits(d("25.0"), d("25"), d("30"))).isTrue();
        assertThat(Limits.withinLimits(d("30.00"), d("25"), d("30"))).isTrue();
        assertThat(Limits.withinLimits(d("24.99"), d("25"), d("30"))).isFalse();
        assertThat(Limits.withinLimits(d("30.01"), d("25"), d("30"))).isFalse();
    }

    @Test
    void averagesWithRounding() {
        assertThat(Limits.average(List.of(d("27"), d("28"), d("28")))).isEqualTo(d("27.67"));
        assertThat(Limits.average(List.of(d("0.1"), d("0.2")))).isEqualTo(d("0.15"));
        assertThatThrownBy(() -> Limits.average(List.of())).isInstanceOf(IllegalArgumentException.class);
    }
}
