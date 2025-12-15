package steps;

public class StepsOrders {

    private static String orderId;

    public StepsOrders() {
    }

    public static void setOrderId(String id) {
        orderId = id;
    }

    public static String getOrderId() {
        return orderId;
    }
}
