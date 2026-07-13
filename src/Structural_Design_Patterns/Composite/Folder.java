package Structural_Design_Patterns.Composite;

import java.util.*;

public class Folder implements FileSystem {
    private String name;
    private List<FileSystem> items = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystem item){
        items.add(item);
    }

    @Override
    public void show(){
        System.out.println("I am a folder: " + name);
        for(FileSystem item : items) {
            item.show();
        }
    }
}
