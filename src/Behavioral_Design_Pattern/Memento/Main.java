package Behavioral_Design_Pattern.Memento;

public class Main {
    static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.setContent("Hello");
        history.save(editor.save());

        editor.setContent("Hello World!");
        history.save(editor.save());

        editor.setContent("Hello World!!!");

        editor.restore(history.undo());
        System.out.println(editor.getContent());
    }
}
