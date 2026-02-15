import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestStock {

    @Test
    public void testRandomPriceChange() {
        Stock nvda = new Stock("NVDA", 178.88);
        nvda.changePriceAtRandom();
        assertTrue(nvda.getPrice() != 178.88);
    }

}
