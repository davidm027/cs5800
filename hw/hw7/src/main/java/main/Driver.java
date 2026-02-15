package main;

import java.util.List;

public class Driver {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        Snack coke = new Snack("Coke", 1.99, 2);
        Snack pepsi = new Snack("Pepsi", 1.99, 6);
        Snack cheetos = new Snack("Cheetos", 2.99, 8);
        Snack doritos = new Snack("Doritos", 2.99, 7);
        Snack kitkat = new Snack("KitKat", 1.49, 5);
        Snack snickers = new Snack("Snickers", 1.49, 1);

        SnackDispenseHandler handlerChain = new SnackDispenseHandler(coke.getName(),
                                                new SnackDispenseHandler(pepsi.getName(),
                                                new SnackDispenseHandler(cheetos.getName(),
                                                new SnackDispenseHandler(doritos.getName(),
                                                new SnackDispenseHandler(kitkat.getName(),
                                                new SnackDispenseHandler(snickers.getName(),
                                                        null))))));

        vendingMachine.addSnacks(List.of(coke, pepsi, cheetos, doritos, kitkat, snickers));
        vendingMachine.setHandlerChain(handlerChain);

        System.out.println("Initial vending machine state:");
        System.out.println(vendingMachine);

        vendingMachine.selectSnack("Coke", 3);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Coke", 1);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Pepsi", 2);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Pepsi", 1);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Doritos", 1);
        vendingMachine.insertMoney(5.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("KitKat", 2);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Snickers", 1);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        vendingMachine.selectSnack("Snickers", 1);
        vendingMachine.insertMoney(3.00);
        vendingMachine.dispenseSnack();

        System.out.println();
        System.out.println("New vending machine state:");
        System.out.println(vendingMachine);
    }
}
