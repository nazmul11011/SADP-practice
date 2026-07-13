package Behavioral_Design_Pattern.Observer;

import java.util.*;

public class NewsAgency implements Subject{
    private String news;
    private List<Observer> observers = new ArrayList<>();

    public void setNews(String news) {
        this.news = news;
        notifyObserver();
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObserver() {
        for(Observer o : observers){
            o.update(news);
        }
    }
}
