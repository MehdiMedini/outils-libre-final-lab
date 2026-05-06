package pricing;

import java.util.List;

public class PricingEngine {

    public double calculate(List<Double> prices,
                            List<Integer> quantities,
                            CustomerType customerType,
                            String discountCode) {

        double subtotal = calculateSubtotal(prices, quantities);
        double discount = calculateDiscount(subtotal, customerType, discountCode);
        double tax = calculateTax(subtotal);

        return subtotal - discount + tax;
    }

    private double calculateSubtotal(List<Double> prices, List<Integer> quantities) {
        double subtotal = 0;

        for (int i = 0; i < prices.size(); i++) {
            subtotal += prices.get(i) * quantities.get(i);
        }

        return subtotal;
    }

    private double calculateDiscount(double subtotal, CustomerType customerType, String discountCode) {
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

    private double calculateTax(double subtotal) {
        return subtotal * 0.18;
    }
}