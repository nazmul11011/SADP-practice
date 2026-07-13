package Structural_Design_Patterns.Proxy;

public class Main {
    static void main(String[] args) {
        FileSystem file1 = new ProxyFile("secret.txt", false);
        FileSystem file2 = new ProxyFile("README.txt", true);

        file1.access();
        file2.access();
    }
}
