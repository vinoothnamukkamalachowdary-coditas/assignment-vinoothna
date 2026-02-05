//7.Create an enum OrderStatus with values: -
//        PLACED - SHIPPED - DELIVERED - CANCELLED
//        Each enum constant should have a message (example: “Order has been
//        placed”).
//        Add a method inside the enum to return the message.
//        Use the enum in a class and print order status details.

enum OrderStatus {
    PLACED("Order has been placed"),
    SHIPPED("Order has been shipped"),
    DELIVERED("Order delivered"),
    CANCELLED("Order cancelled");

    String message;

    OrderStatus(String msg) {
        this.message = msg;
    }

    String getMessage() {
        return message;
    }
}

public class EnumTestOrder {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println(status + " : " + status.getMessage());
    }
}