package Structural_Design_Patterns.Decorator;

public class Main {
    static void main(String[] args) {
        Notifier notifier = new SlackNotifier(
                new FacebookNotifier(
                        new SMSNotifier(
                                new EmailNotifier("exmplae@gmail.com"),
                                "+880122"),
                        "101"),
                "#user");

        notifier.send("Fire detected");
    }
}
