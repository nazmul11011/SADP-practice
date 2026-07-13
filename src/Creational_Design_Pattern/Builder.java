package Creational_Design_Pattern;

// Product
public class House {
    private String foundation;
    private String structure;
    private String roof;
    private String interior;

    public void show() {
        System.out.println("House Details:");
        System.out.println("Foundation: " + foundation);
        System.out.println("Structure: " + structure);
        System.out.println("Roof: " + roof);
        System.out.println("Interior: " + interior);
    }

    // Builder (Inner Class)
    public static class Builder {
        private String foundation;
        private String structure;
        private String roof;
        private String interior;

        public Builder setFoundation(String foundation) {
            this.foundation = foundation;
            return this;
        }

        public Builder setStructure(String structure) {
            this.structure = structure;
            return this;
        }

        public Builder setRoof(String roof) {
            this.roof = roof;
            return this;
        }

        public Builder setInterior(String interior) {
            this.interior = interior;
            return this;
        }

        public House build() {
            House house = new House();
            house.foundation = this.foundation;
            house.structure = this.structure;
            house.roof = this.roof;
            house.interior = this.interior;
            return house;
        }
    }
}

// Client
public class Builder {
    public static void main(String[] args) {
        House house = new House.Builder()
                .setFoundation("Concrete Foundation")
                .setStructure("Brick Structure")
                .setRoof("Steel Roof")
                .setInterior("Modern Interior")
                .build();

        house.show();
    }
}