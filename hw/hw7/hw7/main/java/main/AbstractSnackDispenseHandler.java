package main;

public abstract class AbstractSnackDispenseHandler {

    protected String requestName;
    private AbstractSnackDispenseHandler next;

    public AbstractSnackDispenseHandler(String requestName, AbstractSnackDispenseHandler next) {
        this.requestName = requestName;
        this.next = next;
    }

    public void handleRequest(String requestType) {
        if (next != null) {
            next.handleRequest(requestType);
        }
    }

} 
