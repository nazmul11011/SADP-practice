package Creational_Design_Pattern;

interface Prototype {
    Prototype clone();
}

class House implements Prototype {
    private String foundation;
    private String structure;
    private String roof;

    public House(String foundation, String structure, String roof){
        this.foundation = foundation;
        this.roof = roof;
        this.structure = structure;
    }

    @Override
    public Prototype clone() {
        return new House(this.foundation, this.structure, this.roof);
    }

    public void show() {
        System.out.println("House:");
        System.out.println("Foundation: " + foundation);
        System.out.println("Structure: " + structure);
        System.out.println("Roof: " + roof);
        System.out.println("-------------------");
    }

    public void setRoof(String roof){
        this.roof = roof;
    }
}

public class PrototypeMain {
    static void main() {
        House original = new House("Concrete", "Brick", "wooden");
        original.show();

        House copy1 = (House) original.clone();
        House copy2 = (House) original.clone();

        copy1.setRoof("Steel");
        copy1.setRoof("Glass");

        original.show();
        copy1.show();
        copy2.show();
    }
}
