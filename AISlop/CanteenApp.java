package AISlop;
//252-35-188. Abesh Aziz
public class CanteenApp {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Order[] orders = {
            new Order("Khichuri", 2, 60.0),
            new Order("Singara", 5, 10.0),
            new Order("Tea", 3, 15.0),
            new Order("Chicken Roll", 1, 50.0)
        };

        CanteenLog log = new CanteenLog();
        log.saveOrders(orders, "orders.txt");
        log.readOrders("orders.txt");
        log.readOrders("missing.txt");
    }
}
