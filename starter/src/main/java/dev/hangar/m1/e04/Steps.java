package dev.hangar.m1.e04;

import java.util.Comparator;
import java.util.List;

/** Exercise 4: working with the list of steps of a work order. Use streams. */
public final class Steps {

    private Steps() {
    }

    /** A new list sorted by step number. The input list must not be changed. */
    public static List<Step> sortedByNumber(List<Step> steps) {
        return steps.stream()
                .sorted(Comparator.comparingInt(Step::number))
                .toList();
    }

    /** The numbers of the steps that are not complete yet, in increasing order. */
    public static List<Integer> remaining(List<Step> steps) {
        return steps.stream()
                .filter(s -> !s.isComplete())
                .map(Step::number)
                .sorted()
                .toList();
    }

    /** A work order can be closed when it has at least one step and every step is complete. */
    public static boolean canClose(List<Step> steps) {
        return !steps.isEmpty() && steps.stream().allMatch(Step::isComplete);
    }
}