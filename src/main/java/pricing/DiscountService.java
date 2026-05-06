package pricing;

public class DiscountService {

    public double calculate(double subtotal, CustomerType customerType, String discountCode) {
        double discount = 0;

        if (customerType == CustomerType.VIP) {
            discount += subtotal * 0.1;
        }

        if (discountCode.equals("SAVE10")) {
            discount += subtotal * 0.1;
        } else if (discountCode.equals("SAVE20")) {
            discount += subtotal * 0.2;
        }

        return discount;
    }
}