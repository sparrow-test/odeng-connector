package com.sparrow.tc;

/**
 * Transfer control TC fixture "satisfied".
 * Analyze it in the target project only. Expected result: meets the criteria (no issues).
 */
public final class TcSatisfied {

    private TcSatisfied() {
    }

    /**
     * Returns the larger of two values.
     *
     * @param a first value
     * @param b second value
     * @return the larger value
     */
    public static int max(final int a, final int b) {
        return a >= b ? a : b;
    }
}
