package pricing;

import java.util.List;

public class PricingEngine {

    private final DiscountService discountService = new DiscountService();

    public double calculate(List<Double> prices,
                            List<Integer> quantities,
                            CustomerType customerType,
                            String discountCode) {

        double subtotal = calculateSubtotal(prices, quantities);
        double discount = discountService.calculate(subtotal, customerType, discountCode);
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

    private double calculateTax(double subtotal) {
        return subtotal * 0.18;
    }
}