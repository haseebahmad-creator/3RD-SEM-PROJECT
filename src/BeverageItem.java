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

    @Override
    public String getDescription() {
        String type;
        if (coldDrink) {
            type = "Cold";
        } else {
            type = "Hot";
        }
        return getItemName() + " (" + beverageSize + ", " + type + ") - Rs. " + getPrice();
    }




    }

