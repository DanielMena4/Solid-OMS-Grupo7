public class DeferredPayment extends Payment {

    @Override
    public long pay(long amountCents) {
        // Deferred orders collect nothing today.
        return 0;
    }
}