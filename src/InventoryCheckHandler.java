public class InventoryCheckHandler extends OrderHandler {
    public void handle(Order order) {
        System.out.println("Inventory OK");
        if (next != null) next.handle(order);
    }
}
