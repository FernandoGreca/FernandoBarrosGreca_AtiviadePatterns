package composite;

import java.util.Locale;

public final class SizeFormatter {
    private static final double BYTES_IN_MEGABYTE = 1024.0 * 1024.0;

    private SizeFormatter() {
    }

    public static String toMegabytes(long bytes) {
        return String.format(Locale.US, "%.1f", bytes / BYTES_IN_MEGABYTE);
    }
}
