import main.Snack;
import main.SnackDispenseHandler;
import main.VendingMachine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import main.states.DispensingSnack;
import main.states.Idle;
import main.states.WaitingForMoney;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class TestVendingMachine {

    VendingMachine vendingMachine;

    @BeforeEach
    public void setup() {
        vendingMachine = new VendingMachine();
        vendingMachine.addSnack(new Snack("Doritos", 1.99, 3));
        vendingMachine.addSnack(new Snack("Cheetos", 1.49, 5));
        vendingMachine.addSnack(new Snack("Fritos", 2.49, 0));
        SnackDispenseHandler handlerChain = new SnackDispenseHandler("Fritos",
                new SnackDispenseHandler("Cheetos",
                        new SnackDispenseHandler("Doritos", null)));
        vendingMachine.setHandlerChain(handlerChain);
    }

    @Test
    public void testSelectSnack() {
        vendingMachine.selectSnack("Doritos", 1);
        assertInstanceOf(WaitingForMoney.class, vendingMachine.getState());
    }

    @Test
    public void testSelectSnackEmpty() {
        vendingMachine.selectSnack("Fritos", 1);
        assertInstanceOf(Idle.class, vendingMachine.getState());
    }

    @Test
    public void testSelectSnackNotExist() {
        vendingMachine.selectSnack("Lay's", 1);
        assertInstanceOf(Idle.class, vendingMachine.getState());
    }

    @Test
    public void testInsertMoney() {
        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(2.00);
        assertInstanceOf(DispensingSnack.class, vendingMachine.getState());
    }

    @Test
    public void testInsertMoneyNotEnough() {
        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(1.50);
        assertInstanceOf(Idle.class, vendingMachine.getState());
    }

    @Test
    public void testDispenseSnackCheckState() {
        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(2.00);
        vendingMachine.dispenseSnack();
        assertInstanceOf(Idle.class, vendingMachine.getState());
    }

    @Test
    public void testDispenseSnackCheckHandlers() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;


        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(2.00);

        String expected = """
                Looking for Doritos... (currently at: Fritos)
                Looking for Doritos... (currently at: Cheetos)
                Dispensing: Doritos
                """;
        System.setOut(new PrintStream(outContent));
        vendingMachine.dispenseSnack();
        assertEquals(expected, outContent.toString());

        System.setOut(originalOut);
    }

    @Test
    public void testDispenseSnackCheckQuantity() {
        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(2.00);
        vendingMachine.dispenseSnack();
        assertEquals(2, vendingMachine.getSnack("Doritos").getQuantity());
    }

}
