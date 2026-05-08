import java.io.Serializable;

public class Message implements Serializable {
    public int orderId;
    public String user;
    public String item;
    public double amount;

    public Message(int orderId, String user, String item, double amount) {
        this.orderId = orderId;
        this.user = user;
        this.item = item;
        this.amount = amount;
    }

    public String toString() {
        return "OrderID: " + orderId + ", User: " + user + ", Item: " + item + ", Amount: " + amount;
    }
}