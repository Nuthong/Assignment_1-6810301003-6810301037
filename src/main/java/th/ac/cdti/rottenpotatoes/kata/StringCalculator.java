package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums numbers from a string. */
public final class StringCalculator {

    private StringCalculator() {}

    /** Returns 0 for empty input, or the sum of comma-separated integers. */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (String part : numbers.split(",")) {
            total += Integer.parseInt(part);
        }
        return total;
    }
}