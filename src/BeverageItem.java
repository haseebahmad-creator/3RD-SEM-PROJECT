public class BeverageItem extends MenuItem {

        private String beverageSize;
        private boolean coldDrink;

        public BeverageItem(int id, String name, double price, String beverageSize, boolean coldDrink) {
            super(id, name, price);
            this.beverageSize = beverageSize;
            this.coldDrink = coldDrink;
        }
    public String getBeverageSize() {
        return beverageSize;
    }




    }

