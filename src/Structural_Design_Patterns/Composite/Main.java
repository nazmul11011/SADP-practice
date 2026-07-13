package Structural_Design_Patterns.Composite;

public class Main {
    static void main(String[] args) {
        File f1 = new File("file1.txt");
        File f2 = new File("file2.txt");

        Folder folder = new Folder("NewFolder");
        folder.add(f1);
        folder.add(f2);

        Folder root = new Folder("Root");
        root.add(folder);

        root.show();
    }
}
