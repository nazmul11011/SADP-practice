package Code_Smells;

//class Employee {
//    private String type;
//    private double baseSalary;
//
//    public Employee(String type, double baseSalary) {
//        this.type = type;
//        this.baseSalary = baseSalary;
//    }
//
//    public double calculatePay() {
//        switch (type) {
//            case "Manager":
//                return baseSalary + 10000;
//            case "Developer":
//                return baseSalary + 5000;
//            case "Intern":
//                return baseSalary;
//            default:
//                throw new IllegalArgumentException("Unknown employee type");
//        }
//    }
//}

abstract class Employee {
    protected double baseSalary;

    public Employee(double baseSalary){
        this.baseSalary = baseSalary;
    }

    public abstract double calculatePay();
}

class Manager extends Employee {
    public Manager(double baseSalary) {
        super(baseSalary);
    }

    @Override
    public double calculatePay(){
        return baseSalary;
    }
}

class Developer extends Employee {
    public Developer(double baseSalary) {
        super(baseSalary);
    }

    @Override
    public double calculatePay(){
        return baseSalary;
    }
}

class Intern extends Employee {
    public Intern(double baseSalary) {
        super(baseSalary);
    }

    @Override
    public double calculatePay(){
        return baseSalary;
    }
}

public class Switch_Statement {
    public static void main(){
        Employee manager = new Manager(50000);
        Employee developer = new Developer(30000);
        Employee intern = new Intern(10000);

        System.out.println(manager.calculatePay());
        System.out.println(developer.calculatePay());
        System.out.println(intern.calculatePay());
    }
}
