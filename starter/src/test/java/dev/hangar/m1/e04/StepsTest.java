package dev.hangar.m1.e04;

import static dev.hangar.m1.e03.StepStatus.DONE;
import static dev.hangar.m1.e03.StepStatus.INSPECTED;
import static dev.hangar.m1.e03.StepStatus.OUT_OF_LIMITS;
import static dev.hangar.m1.e03.StepStatus.PENDING;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class StepsTest {

    private final Step jack = new Step(1, "Jack the aircraft", DONE, false);
    private final Step torque = new Step(2, "Torque the wheel nut", OUT_OF_LIMITS, true);
    private final Step pressure = new Step(3, "Check tyre pressure", PENDING, false);

    @Test
    void sortsByNumberWithoutChangingTheInput() {
        List<Step> input = new ArrayList<>(List.of(pressure, jack, torque));

        List<Step> sorted = Steps.sortedByNumber(input);

        assertThat(sorted).containsExactly(jack, torque, pressure);
        assertThat(input).containsExactly(pressure, jack, torque);
    }

    @Test
    void listsRemainingStepNumbers() {
        assertThat(Steps.remaining(List.of(pressure, jack, torque))).containsExactly(2, 3);
        var inspectedTorque = new Step(2, "Torque the wheel nut", INSPECTED, true);
        assertThat(Steps.remaining(List.of(jack, inspectedTorque))).isEmpty();
    }

    @Test
    void closesOnlyWhenEverythingIsComplete() {
        assertThat(Steps.canClose(List.of(jack, torque, pressure))).isFalse();
        var doneButNotInspected = new Step(2, "Torque the wheel nut", DONE, true);
        assertThat(Steps.canClose(List.of(jack, doneButNotInspected))).isFalse();
        var inspected = new Step(2, "Torque the wheel nut", INSPECTED, true);
        assertThat(Steps.canClose(List.of(jack, inspected))).isTrue();
    }

    @Test
    void emptyWorkOrderCannotBeClosed() {
        assertThat(Steps.canClose(List.of())).isFalse();
    }
}
