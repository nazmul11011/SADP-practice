package Code_Smells;

//class Payroll {
//    public double calculatePay(Employee employee) {
//        if (employee.getYearsOfService() >= 5 && employee.isFullTime()) {
//            return employee.getSalary() + employee.getBonus();
//        } else {
//            return employee.getSalary();
//        }
//    }
//}

//public class Decompose_Conditional {
//    public double calculatePay(Employee employee) {
//        if (isEligibleForBonus(employee)) {
//            return calculateBonusPay(employee);
//        } else {
//            return calculateRegularPay(employee);
//        }
//    }
//
//    private boolean isEligibleForBonus(Employee employee){
//        return employee.getYearsOfService() >= 5 && employee.isFullTime();
//    }
//
//    private double calculateBonusPay(Employee employee){
//        return employee.getSalary() + employee.getBonus();
//    }
//
//    private double calculateRegularPay(Employee employee){
//        return employee.getSalary();
//    }
//}
