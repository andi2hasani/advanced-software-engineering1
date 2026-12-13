import java.util.Locale;

/**
 * Owns the formatting of reservation confirmation SMS messages.
 * Delivery is simulated by recording the returned message in MemoryStore.
 */
public final class SMS {

    public String createConfirmation(String studentName, String courseTitle,
                                     int amountInCents) {
        if (studentName == null || courseTitle == null || amountInCents < 0) {
            throw new IllegalArgumentException("Invalid SMS data");
        }

        String formattedPrice = String.format(
                Locale.ROOT,
                "%d,%02d €",
                amountInCents / 100,
                amountInCents % 100
        );

        return studentName + ", " + courseTitle
                + " u konfirmua për " + formattedPrice;
    }
}
