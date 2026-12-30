package ge.urju.automationexercise.model;

public record PaymentCard(
        String nameOnCard,
        String number,
        String cvc,
        String expiryMonth,
        String expiryYear) {

    public static PaymentCard fake() {
        return new PaymentCard("Test User", "4242424242424242", "123", "12", "2030");
    }
}
