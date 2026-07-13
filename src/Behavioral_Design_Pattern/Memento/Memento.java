package Behavioral_Design_Pattern.Memento;

//memento
public class Memento {
    private final String state;

    public Memento(String state){
        this.state = state;
    }

    public String getState(){
        return state;
    }
}
