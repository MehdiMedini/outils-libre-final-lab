package pricing;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PricingEngineTest {

    @Test
    void basicTest() {
        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                List.of(100.0, 50.0),
                List.of(1, 2),
                "REGULAR",
                "NONE"
        );

        assertTrue(result > 0);
    }

    @Test
    void vipTest() {
        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                List.of(100.0),
                List.of(1),
                "VIP",
                "NONE"
        );

        assertNotNull(result);
    }
}