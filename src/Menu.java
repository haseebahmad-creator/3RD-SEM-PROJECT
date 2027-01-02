public class Menu {

        private MenuItem[] items = new MenuItem[50];
        private int itemCount = 0;


    public int getItemCount() {
        return itemCount;
    }
        public void addItem(MenuItem item) {
            if (itemCount < items.length && findItem(item.getItemId()) == null) {
                items[itemCount] = item;
                itemCount++;
            }
        }
        public boolean removeItem(int itemId) {
            for (int i = 0; i < itemCount; i++) {
                if (items[i].getItemId() == itemId) {
                    for (int j = i; j < itemCount - 1; j++) {
                        items[j] = items[j + 1];
                    }
                    itemCount--;
                    items[itemCount] = null;
                    return true;
                }
            }
            return false;
        }
        public MenuItem findItem(int itemId) {
            for (int i = 0; i < itemCount; i++) {
                if (items[i].getItemId() == itemId) {
                    return items[i];
                }
            }
            return null;
        }
        public void displayMenu() {
            for (int i = 0; i < itemCount; i++) {
                System.out.println(items[i].getDescription());
            }
        }


    }