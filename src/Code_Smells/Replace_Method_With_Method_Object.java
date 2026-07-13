package Code_Smells;

//class Order {
//    public double calculatePrice(int quantity, double unitPrice, double discountRate) {
//        double basePrice = quantity * unitPrice;
//        double discount = basePrice * discountRate;
//        double finalPrice = basePrice - discount;
//
//        return finalPrice;
//    }
//}

public class Replace_Method_With_Method_Object {
    public double calculatePrice(int quantity, double unitPrice, double discountRate) {
        return new PriceCalculator(quantity, unitPrice, discountRate).compute();
    }
}

class PriceCalculator {
    private int quantity;
    private double unitPrice;
    private double discountRate;

    public PriceCalculator(int quantity, double unitPrice, double discountRate){
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discountRate = discountRate;
    }

    public double compute(){
        double basePrice = calculateBasePrice();
        double discount = calculateDiscount(basePrice);
        return basePrice - discount;
    }

    private double calculateDiscount(double basePrice) {
        return basePrice * discountRate;
    }

    private double calculateBasePrice(){
        return quantity * unitPrice;
    }
}
