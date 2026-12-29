package dev.hangar.m1.e04;

import dev.hangar.m1.e03.StepStatus;

/** One step of a work order. Given: nothing to change here. */
public record Step(int number, String instruction, StepStatus status, boolean requiresInspection) {

    public boolean isComplete() {
        return status.isComplete(requiresInspection);
    }
}
