package Structural_Design_Patterns.Proxy;

public class RealFile implements FileSystem {
    private String name;

    public RealFile(String name) {
        this.name = name;
    }

    @Override
    public void access(){
        System.out.println("Accessing file: " + name);
    }
}
