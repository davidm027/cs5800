package main.states;

import main.Snack;
import main.SnackDispenseHandler;
import main.VendingMachine;

import java.util.Optional;

public class Idle implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine machine, String snackName, int desiredQuantity) {
        Snack snack = machine.getSnack(snackName);
        if (snack == null) {
            System.out.println("Desired snack '" + snackName + "' does not exist.");
            return;
        }
        if (snack.getQuantity() == 0) {
            System.out.println("Desired snack '" + snackName + "' is out of stock.");
        } else {
            System.out.println("You decided to purchase " + desiredQuantity + " " + snackName +
                    " for " + String.format("$%.2f", (machine.getSnack(snackName).getPrice() * desiredQuantity)));
            machine.setState(new WaitingForMoney(snack, desiredQuantity));
        }
    }

    @Override
    public void insertMoney(VendingMachine machine, double insertedTotal) {
        // do nothing
    }

    @Override
    public void dispenseSnack(VendingMachine machine, SnackDispenseHandler handlerChain) {
        // do nothing
    }

}
