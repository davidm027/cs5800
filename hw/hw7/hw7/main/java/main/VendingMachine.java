package main;

import main.states.Idle;
import main.states.StateOfVendingMachine;

import java.awt.*;
import java.security.KeyPair;
import java.util.*;
import java.util.List;

public class VendingMachine {

    private StateOfVendingMachine state = new Idle();
    private final Map<String, Snack> snacks = new HashMap<>();
    private SnackDispenseHandler handlerChain;

    public StateOfVendingMachine getState() {
        return this.state;
    }

    public void setState(StateOfVendingMachine state) {
        this.state = state;
    }

    public void setHandlerChain(SnackDispenseHandler handlerChain) {
        this.handlerChain = handlerChain;
    }

    public Map<String, Snack> getSnacks() {
        return this.snacks;
    }

    public void selectSnack(String snackName, int desiredQuantity) {
        this.getState().selectSnack(this, snackName, desiredQuantity);
    }

    public void insertMoney(double insertedTotal) {
        this.getState().insertMoney(this, insertedTotal);
    }

    public void dispenseSnack() {
        this.getState().dispenseSnack(this, this.handlerChain);
    }

    public void addSnack(Snack snack) {
        this.snacks.put(snack.getName(), snack);
    }

    public void addSnacks(List<Snack> snacks) {
        for (Snack s : snacks) {
            this.addSnack(s);
        }
    }

    public Snack getSnack(String snackName) {
        return this.getSnacks().get(snackName);
    }

    public void reduceQuantity(String snackName, int desiredQuantity) {
        int previousQuantity = this.getSnack(snackName).getQuantity();
        this.getSnack(snackName).setQuantity(previousQuantity - desiredQuantity);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("--- VENDING MACHINE ---\n");
        this.getSnacks().forEach((_, v) -> sb.append(v.getName())
                .append(": \n- Price: ")
                .append(v.getPrice())
                .append("\n")
                .append("- Quantity: ")
                .append(v.getQuantity())
                .append("\n"));
        return sb.toString();
    }

}
