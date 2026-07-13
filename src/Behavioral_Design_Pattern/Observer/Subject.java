package Behavioral_Design_Pattern.Observer;

public interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObserver();
}
