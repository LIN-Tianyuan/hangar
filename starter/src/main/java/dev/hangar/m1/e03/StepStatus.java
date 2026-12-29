
package dev.hangar.m1.e03;

/** Exercise 3: the status of one step of a work order (same values as in Hangar). */
public enum StepStatus {
    PENDING,
    OUT_OF_LIMITS,
    DONE,
    INSPECTED;

    /**
     * Is this step finished, so that it no longer blocks closing the work order?
     * PENDING and OUT_OF_LIMITS: never.
     * DONE: only if the step does not require an inspector.
     * INSPECTED: always.
     */
    public boolean isComplete(boolean requiresInspection) {
        return switch (this) {
            case PENDING, OUT_OF_LIMITS -> false;
            case DONE -> !requiresInspection;
            case INSPECTED -> true;
        };
    }

    /** French label for the technician's screen. */
    public String labelFr() {
        return switch (this) {
            case PENDING -> "À faire";
            case OUT_OF_LIMITS -> "Hors tolérance";
            case DONE -> "Fait";
            case INSPECTED -> "Inspecté";
        };
    }
}