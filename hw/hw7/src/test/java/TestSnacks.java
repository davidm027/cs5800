import main.Snack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSnacks {

    Snack doritos;

    @BeforeEach
    public void setup() {
        doritos = new Snack("Doritos", 1.99, 3);
    }

    @Test
    public void testGetName() {
        assertEquals("Doritos", doritos.getName());
    }

    @Test
    public void testGetPrice() {
        assertEquals(1.99, doritos.getPrice(), 0.001);
    }

    @Test
    public void testGetQuantity() {
        assertEquals(3, doritos.getQuantity());
    }

}
