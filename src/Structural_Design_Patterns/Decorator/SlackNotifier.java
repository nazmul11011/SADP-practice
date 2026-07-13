package Structural_Design_Patterns.Decorator;

public class SlackNotifier extends NotifierDecorator{
    private String channel;

    public SlackNotifier(Notifier notifier, String channel){
        super(notifier);
        this.channel = channel;
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Sending Slack message to channel " + channel + ": " + message);
    }
}
