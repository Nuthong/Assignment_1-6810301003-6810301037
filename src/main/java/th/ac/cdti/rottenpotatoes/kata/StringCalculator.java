package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums numbers from a string. */
public final class StringCalculator {

    private StringCalculator() {}

    /** Returns 0 for empty input, or the sum of one or two integers. */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }

        String[] parts = numbers.split(",");
        if (parts.length == 2) {
            return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
        }

        return Integer.parseInt(numbers);
    }
}