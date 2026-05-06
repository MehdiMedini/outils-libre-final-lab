package pricing;

public class TaxService {

    public double calculate(double subtotal) {
        return subtotal * 0.18;
    }
}