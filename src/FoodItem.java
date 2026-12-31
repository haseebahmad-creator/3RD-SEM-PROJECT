public class FoodItem extends MenuItem {
private String foodcategory;
private int preprationtime;
public FoodItem(int id,String name,double price,String foodcategory,int preprationtime){
    super(id,name,price);
    this.foodcategory=foodcategory;
    this.preprationtime=preprationtime;


   }
    public int getPreparationTime() { return preprationtime; }
   @Override
   public String getDescription() {
       return getItemName() + " (" + foodcategory + ", " + preprationtime + " min) - Rs. " + getPrice();
   }
   }



