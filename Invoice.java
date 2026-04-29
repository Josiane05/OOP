public class Invoice implements Payable {
    private String partNumber;
    private String partDescription;
    private int quantity;
    private double pricePerItem;

    public Invoice(String partNumber, String partDescription,
            int quantity, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }

    public String toString() {
        return "Invoice | Part#: " + partNumber +
               " | Description: " + partDescription +
               " | Quantity: " + quantity +
               " | Price Per Item: $" + pricePerItem;
    }
}