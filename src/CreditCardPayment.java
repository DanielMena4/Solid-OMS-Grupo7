public class CreditCardPayment extends Payment {

    @Override
    public long pay(long amountCents) {
        return amountCents;
    }
}