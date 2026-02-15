package main;

public class SnackDispenseHandler extends AbstractSnackDispenseHandler {

    public SnackDispenseHandler(String requestName, AbstractSnackDispenseHandler next) {
        super(requestName, next);
    }

    public void handleRequest(String requestType) {
        if (requestType.equals(this.requestName)) {
            System.out.println("Dispensing: " + requestType);
        } else {
            System.out.println("Looking for " + requestType + "... (currently at: " + this.requestName + ")");
            super.handleRequest(requestType);
        }
    }

}
