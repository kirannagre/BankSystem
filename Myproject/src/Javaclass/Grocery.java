package Javaclass;


class GroceryItem{
	String Name;
	int quantity;
	Double price;

	GroceryItem(String Name, int quality, Double price){
		
		this.Name = Name;
		this.quantity = quantity;
		this.price = price;
				
	}
	
	
void displayItem() {
System.out.println("Item:" + Name + "quantity:" +quantity+ "price:$" +price);
	
	
}
	
}


class GroceryShop {
	 String shopName;
	 GroceryItem[] items;
	 int itemCount;

	 GroceryShop(String shopName, int maxItems) {
	     this.shopName = shopName;
	     items = new GroceryItem[maxItems];
	     itemCount = 0;

	 }
	     void addItem(String name, int quantity, double price) {
         if (itemCount < items.length) {
	             items[itemCount] = new GroceryItem(name, quantity, price);
             itemCount++;
	         } else {
	             System.out.println("Cannot add more items. Inventory is full.");
	         }
	     }

	     // Method to display all items
	     void displayInventory() {
	         System.out.println("\nInventory of " + shopName + ":");
	         for (int i = 0; i < itemCount; i++) {
	             items[i].displayItem();
	         }
	     }
	    }


public class Grocery {

	public static void main(String[] args) {
		GroceryShop shop = new GroceryShop("Green Grocery", 5);

	     shop.addItem("Rice", 100, 1.25);
	     shop.addItem("Sugar", 50, 0.90);
	     shop.addItem("Milk", 20, 1.10);

	     shop.displayInventory();
	}
}




