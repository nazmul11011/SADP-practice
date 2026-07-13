package Structural_Design_Patterns.Proxy;

public class ProxyFile implements FileSystem {
    private RealFile realfile;
    private String name;
    private boolean hasPermission;

    public ProxyFile(String name, boolean hasPermission){
        this.name = name;
        this.hasPermission = hasPermission;
    }

    @Override
    public void access(){
        if(!hasPermission){
            System.out.println("Access denied to file: " + name);
            return;
        }

        if(realfile == null){
            realfile = new RealFile(name);
        }

        realfile.access();
    }
}
