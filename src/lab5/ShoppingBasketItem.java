package lab5;

public class ShoppingBasketItem {
	String productName;
	int quantity;
	double price;

	public ShoppingBasketItem(String productName, int quantity, double price) {
		this.productName = productName; 
		this.quantity = quantity; 
		this.price = price;
	}

	public String getDetails() {
		return ("Product: " + productName +
				" Quantity: " + quantity +
				" Price: £" + price);
	}
}
