package Behavioral_Design_Pattern.Memento;

import java.util.Stack;

// caretaker
public class History {
    private Stack<Memento> history = new Stack<>();

    public void save(Memento memento){
        history.push(memento);
    }

    public Memento undo(){
        return history.pop();
    }
}
