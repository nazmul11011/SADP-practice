package Structural_Design_Patterns.Composite;

public class File implements FileSystem {
    private String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public void show(){
        System.out.println("I am a file: " + name);
    }
}
