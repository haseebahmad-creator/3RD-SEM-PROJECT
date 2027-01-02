public class OrderItem {

        private MenuItem menuItem;
        private int quantity;
        public OrderItem(MenuItem menuItem,int quantity){
            this.menuItem=menuItem;

            this.quantity=1;

        }

        public MenuItem getMenuItem() {
            return menuItem;
        }


        public int getQuantity() {
            return quantity;
        }
        public void setQuantity(int quantity) {
            if (quantity>0){
                this.quantity=quantity;
            }
        }

        public double calculateSubtotle(){
            return menuItem.getPrice() *quantity;
        }
    }


