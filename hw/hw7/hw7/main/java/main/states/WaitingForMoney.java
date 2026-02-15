package main.states;

import main.Snack;
import main.SnackDispenseHandler;
import main.VendingMachine;

public class WaitingForMoney implements StateOfVendingMachine {

    private final Snack desiredSnack;
    private final int desiredQuantity;

    public WaitingForMoney(Snack desiredSnack, int desiredQuantity) {
        this.desiredSnack = desiredSnack;
        this.desiredQuantity = desiredQuantity;
    }

    @Override
    public void dispenseSnack(VendingMachine machine, SnackDispenseHandler handlerChain) {
        // do nothing
    }

    @Override
    public void selectSnack(VendingMachine machine, String snackName, int desiredQuantity) {
        // do nothing
    }

    @Override
    public void insertMoney(VendingMachine machine, double insertedTotal) {

        if (desiredSnack.getQuantity() < desiredQuantity) {
            System.out.println("Not enough stock of '" + desiredSnack.getName() + "' to purchase.");
            machine.setState(new Idle());
            return;
        }

        System.out.printf("Inserted: $%.2f%n", insertedTotal);

        if (insertedTotal < (desiredSnack.getPrice() * desiredQuantity)) {
            System.out.println("Not enough money.");
            machine.setState(new Idle());
            return;
        }

        double change = insertedTotal - (desiredSnack.getPrice() * desiredQuantity);
        if (change != 0) {
            System.out.printf("Dispensing $%.2f in change%n", change);
        }
        machine.setState(new DispensingSnack(desiredSnack, desiredQuantity));
    }

}
