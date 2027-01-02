package ge.urju.automationexercise.model;

public record ContactMessage(
        String name,
        String email,
        String subject,
        String message) {

    public static ContactMessage fake() {
        return withEmail("qa.contact@example.com");
    }

    public static ContactMessage withEmail(String email) {
        return new ContactMessage("QA User", email, "Test subject", "This is a test message.");
    }
}
