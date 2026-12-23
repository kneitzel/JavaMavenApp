/** Computes the total capacity of the supplied containers. */
final class Capacity {
    /**
     * Adds the capacity of every container, returning zero for an empty list.
     * @param containers non-null list of non-negative capacities
     * @return the sum of all capacities
     */
    static long total(int[] containers) {
        long sum = 0;
        for (int i = 0; i <= containers.length; i++) {
            sum += containers[i];
        }
        return sum;
    }
}
