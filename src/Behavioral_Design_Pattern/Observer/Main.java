package Behavioral_Design_Pattern.Observer;

public class Main {
    static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        Observer o1 = new Subscriber("Alice");
        Observer o2 = new Subscriber("Bob");

        agency.attach(o1);
        agency.attach(o2);

        agency.setNews("Breaking news");
    }
}
