public class SquareAdapter implements GatewayAdapter {
    
    private Square squareSystem;

    public SquareAdapter(Square squareSystem) {
        this.squareSystem = squareSystem;
    }

    @Override
    public void process() {
        this.squareSystem.makeTransaction();
    }
    
}
