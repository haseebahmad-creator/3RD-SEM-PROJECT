public class Order {
    private  static int nextid=1;
    private int OrderID;
    private OrderItem [] orderItems=new OrderItem[50];
    private int itemCount=0;
    private String orderStatus="NEW";

    public Order(){
        OrderID=nextid;
        nextid++;
    }

    public static void setNextid(int nextid) {
        Order.nextid = nextid;
    }
    void addOrderItem(OrderItem item){
        for (int i=0;i<orderItems.length; i++){
            if(orderItems[i].getMenuItem() == item.getMenuItem()) {
                orderItems[i].setQuantity(orderItems[i].getQuantity() + item.getQuantity());
                return;
            }
        }
        if (itemCount < orderItems.length) {
            orderItems[itemCount] = item;
            itemCount++;
        }
    }
}


