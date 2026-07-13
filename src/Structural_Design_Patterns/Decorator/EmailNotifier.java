package Structural_Design_Patterns.Decorator;

public class EmailNotifier implements Notifier {
    private String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    @Override
    public void send(String message) {
        System.out.println("Sending EMAIL to " + email + ": " + message);
    }
}
