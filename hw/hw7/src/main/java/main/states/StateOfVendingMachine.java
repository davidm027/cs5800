package main.states;

import main.SnackDispenseHandler;
import main.VendingMachine;

public interface StateOfVendingMachine {
    void selectSnack(VendingMachine machine, String snackName, int desiredQuantity);
    void insertMoney(VendingMachine machine, double insertedTotal);
    void dispenseSnack(VendingMachine machine, SnackDispenseHandler handlerChain);
}
