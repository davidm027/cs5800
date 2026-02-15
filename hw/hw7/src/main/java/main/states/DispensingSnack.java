package main.states;

import main.Snack;
import main.SnackDispenseHandler;
import main.VendingMachine;

public class DispensingSnack implements StateOfVendingMachine {

    private Snack snack;
    private int desiredQuantity;

    public DispensingSnack(Snack snack, int desiredQuantity) {
        this.snack = snack;
        this.desiredQuantity = desiredQuantity;
    }

    @Override
    public void selectSnack(VendingMachine machine, String snackName, int desiredQuantity) {
        // do nothing
    }

    @Override
    public void insertMoney(VendingMachine machine, double insertedTotal) {
        // do nothing
    }

    @Override
    public void dispenseSnack(VendingMachine machine, SnackDispenseHandler handlerChain) {
        handlerChain.handleRequest(this.snack.getName());
        machine.reduceQuantity(snack.getName(), desiredQuantity);
        machine.setState(new Idle());
    }

}
