package pricing;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PricingEngineTest {

    @Test
    void shouldCalculateTotalWithoutDiscount() {
        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                List.of(100.0),
                List.of(1),
                CustomerType.REGULAR,
                "NONE"
        );

        // subtotal = 100, tax = 18 → total = 118
        assertEquals(118.0, result, 0.01);
    }

    @Test
    void shouldApplyVipDiscount() {
        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                List.of(100.0),
                List.of(1),
                CustomerType.VIP,
                "NONE"
        );

        // subtotal = 100
        // VIP discount = 10 → 90
        // tax = 18 → total = 108
        assertEquals(108.0, result, 0.01);
    }
}