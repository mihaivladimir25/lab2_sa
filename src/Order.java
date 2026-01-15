public class Order {
    private static long counter = 1;
    private long id;
    private String product;
    private String status;

    public Order() {
        this.id = counter++;
    }

    public long getId() { return id; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
