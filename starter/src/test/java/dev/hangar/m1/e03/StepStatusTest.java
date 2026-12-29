package dev.hangar.m1.e03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StepStatusTest {

    @Test
    void pendingAndOutOfLimitsAreNeverComplete() {
        assertThat(StepStatus.PENDING.isComplete(false)).isFalse();
        assertThat(StepStatus.PENDING.isComplete(true)).isFalse();
        assertThat(StepStatus.OUT_OF_LIMITS.isComplete(false)).isFalse();
        assertThat(StepStatus.OUT_OF_LIMITS.isComplete(true)).isFalse();
    }

    @Test
    void doneIsCompleteOnlyWithoutInspection() {
        assertThat(StepStatus.DONE.isComplete(false)).isTrue();
        assertThat(StepStatus.DONE.isComplete(true)).isFalse();
    }

    @Test
    void inspectedIsAlwaysComplete() {
        assertThat(StepStatus.INSPECTED.isComplete(true)).isTrue();
        assertThat(StepStatus.INSPECTED.isComplete(false)).isTrue();
    }

    @Test
    void frenchLabels() {
        assertThat(StepStatus.PENDING.labelFr()).isEqualTo("À faire");
        assertThat(StepStatus.OUT_OF_LIMITS.labelFr()).isEqualTo("Hors tolérance");
        assertThat(StepStatus.DONE.labelFr()).isEqualTo("Fait");
        assertThat(StepStatus.INSPECTED.labelFr()).isEqualTo("Inspecté");
    }
}
