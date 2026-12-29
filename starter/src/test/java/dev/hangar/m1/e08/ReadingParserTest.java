package dev.hangar.m1.e08;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.hangar.m1.e07.Reading;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ReadingParserTest {

    @Test
    void parsesTorqueAndPressure() {
        assertThat(ReadingParser.parse("27 N.m")).isEqualTo(new Reading.Torque(new BigDecimal("27")));
        assertThat(ReadingParser.parse("  27   n.m ")).isEqualTo(new Reading.Torque(new BigDecimal("27")));
        assertThat(ReadingParser.parse("14,1 bar")).isEqualTo(new Reading.Pressure(new BigDecimal("14.1")));
        assertThat(ReadingParser.parse("14.1 BAR")).isEqualTo(new Reading.Pressure(new BigDecimal("14.1")));
    }

    @Test
    void parsesVisualChecks() {
        assertThat(ReadingParser.parse("ok")).isEqualTo(new Reading.Visual(true, ""));
        assertThat(ReadingParser.parse("NOK: cracked")).isEqualTo(new Reading.Visual(false, "cracked"));
        assertThat(ReadingParser.parse("nok:worn tread")).isEqualTo(new Reading.Visual(false, "worn tread"));
    }

    @Test
    void refusesEmptyInput() {
        assertThatThrownBy(() -> ReadingParser.parse("   "))
                .isInstanceOf(InvalidReadingException.class);
        assertThatThrownBy(() -> ReadingParser.parse(null))
                .isInstanceOf(InvalidReadingException.class);
    }

    @Test
    void refusesUnknownUnit() {
        assertThatThrownBy(() -> ReadingParser.parse("27 kg"))
                .isInstanceOf(InvalidReadingException.class)
                .hasMessageContaining("27 kg");
        assertThatThrownBy(() -> ReadingParser.parse("27"))
                .isInstanceOf(InvalidReadingException.class);
    }

    @Test
    void keepsTheCauseWhenTheNumberIsWrong() {
        assertThatThrownBy(() -> ReadingParser.parse("abc N.m"))
                .isInstanceOf(InvalidReadingException.class)
                .hasCauseInstanceOf(NumberFormatException.class)
                .satisfies(e -> assertThat(((InvalidReadingException) e).input()).isEqualTo("abc N.m"));
    }
}
