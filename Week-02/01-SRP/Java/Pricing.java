
public final class Pricing {

    public int calculate(String plan, int feeInCents) {
        if (feeInCents < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }

        if ("STUDENT".equals(plan)) {
            return feeInCents * 90 / 100;
        }
        return feeInCents;
    }
}
