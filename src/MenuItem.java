public abstract class MenuItem {
    private int itemId;
    private String itemName;
    private double price;
    private boolean available;

    public MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        setPrice(price);
        this.available = true;
    }
    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
    public abstract String getDescription();

}